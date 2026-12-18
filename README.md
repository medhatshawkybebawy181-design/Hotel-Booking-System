# Hotel Booking System — Starter (Angular 14)

هذه نسخة بداية تعليمية وليست المشروع النهائي. تحتوي حاليًا على CRUD للفنادق فقط.

## التقنيات
- Backend: Java 17 + Spring Boot 3.4.5 + Maven
- Frontend: Angular 14.2.12 + TypeScript 4.8
- Database: MySQL

## تشغيل قاعدة البيانات
افتح MySQL Workbench ونفّذ `database/hotelbooking.sql`.
عدّل username/password في `backend/src/main/resources/application.properties` حسب إعداد MySQL عندك.

## تشغيل Backend
افتح مجلد `backend` في IntelliJ كمشروع Maven، اعمل Reload Maven، ثم شغّل `HotelBookingApplication.java`.
الرابط: http://localhost:8080/api/hotels

## تشغيل Frontend
Angular 14 يحتاج Node.js 14.15+ أو 16.10+؛ يُفضّل Node 16 LTS.
افتح Terminal داخل مجلد `frontend` ونفّذ:

```bash
npm install
npm start
```

ثم افتح http://localhost:4200

## ملاحظات
- Security حاليًا يسمح بالطلبات مؤقتًا حتى نضيف JWT ونجربه بشكل صحيح. لا تعتبر هذه نسخة محمية للاستخدام الحقيقي.
- JWT وRegister/Login وRooms وBookings وPDF إثبات JWT لم تُنفّذ بعد؛ هنضيفها تدريجيًا بعد تشغيل CRUD وفهمه.
- لو ظهر خطأ في Maven أو Angular، ابعت نص الخطأ كاملًا قبل تغيير أي إعداد.
