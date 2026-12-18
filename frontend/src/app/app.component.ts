import { Component, OnInit } from '@angular/core';
import { Hotel } from './hotel';
import { HotelService } from './hotel.service';
@Component({ selector: 'app-root', template: `
 <main class="container"><h1>Hotel Booking System</h1><p>Manage hotels</p>
 <form (ngSubmit)="saveHotel()"><input name="name" [(ngModel)]="form.name" placeholder="Hotel name" required><input name="city" [(ngModel)]="form.city" placeholder="City" required><input name="address" [(ngModel)]="form.address" placeholder="Address"><textarea name="description" [(ngModel)]="form.description" placeholder="Description"></textarea><button type="submit">{{editingId ? 'Update' : 'Add Hotel'}}</button><button type="button" class="gray" (click)="reset()">Clear</button></form>
 <p>{{message}}</p><section *ngFor="let hotel of hotels" class="hotel"><div><h3>{{hotel.name}}</h3><p>{{hotel.city}} — {{hotel.address}}</p><p>{{hotel.description}}</p></div><div><button class="gray" (click)="edit(hotel)">Edit</button><button class="red" (click)="remove(hotel.id!)">Delete</button></div></section>
 </main>` , styles: [` .container{max-width:850px;margin:40px auto;padding:20px;font-family:Arial;color:#263238} form{display:grid;gap:10px;padding:18px;background:#f3f5f8;border-radius:8px} input,textarea{padding:11px;border:1px solid #ccd2dc;border-radius:5px;font:inherit} textarea{min-height:70px} button{padding:10px 15px;margin:4px;border:0;border-radius:5px;background:#2457a7;color:white;cursor:pointer}.gray{background:#667085}.red{background:#bd3428}.hotel{display:flex;justify-content:space-between;align-items:center;border-bottom:1px solid #ddd;padding:12px 0}`] })
export class AppComponent implements OnInit {
 hotels: Hotel[] = []; editingId: number | null = null; message = '';
 form: Hotel = { name: '', city: '', address: '', description: '' };
 constructor(private service: HotelService) {}
 ngOnInit(): void { this.load(); }
 load(): void { this.service.getHotels().subscribe({next: data => this.hotels = data, error: () => this.message = 'Could not load hotels. Check backend and database.'}); }
 saveHotel(): void { const request = this.editingId ? this.service.updateHotel(this.editingId, this.form) : this.service.addHotel(this.form); request.subscribe({next: () => {this.message = 'Saved successfully'; this.reset(); this.load();}, error: () => this.message = 'Could not save hotel'}); }
 edit(hotel: Hotel): void { this.editingId = hotel.id ?? null; this.form = {...hotel}; }
 remove(id: number): void { if(confirm('Delete this hotel?')) this.service.deleteHotel(id).subscribe({next: () => {this.message='Deleted';this.load();},error:()=>this.message='Could not delete'}); }
 reset(): void { this.editingId=null; this.form={name:'',city:'',address:'',description:''}; }
}
