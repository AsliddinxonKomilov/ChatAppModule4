💬 ChatApp (Console Version)
Bu loyiha — Java-da noldan yozilgan kichik bir chat tizimi. Dasturni shunchaki "console ga yozish o'yini" deb emas, balki Java-ning Serialization, Regex va OOP prinsiplarini amalda qo'llash uchun yaratdim.
🚀 Nimalar qila oladi?
Ro'yxatdan o'tish: Ism, yosh va email orqali akkaunt ochish.
Aqlli tekshiruv: Email va parolni Regex bilan tekshiradi (xato yozsangiz, o'tkazmaydi).
Fayllar bilan ishlash: Ma'lumotlar txt fayllarda saqlanadi. Dasturni o'chirib yoqsangiz ham, userlar va xabarlar joyida turadi.
Chat mantiqi: Xabar yuborish va tarixni (history) ko'rish imkoniyati bor.
🛠 Texnologiyalar
Java JDK 21+
Collections Framework (List, ArrayList)
File I/O (ObjectOutputStream/InputStream)
Regex (Pattern, Matcher)
📂 Strukturasi
model — User va Message klasslari.
service — Ro'yxatdan o'tish va chat mantiqi.
repository — Fayllarni saqlash va yuklash.
util — Validator va Logger sozlamalari.
🏃 Qanday ishga tushirish kerak?
Repozitoriyni klon qiling.
Main.javani Run qiling.
Avval registratsiya, keyin login qilib chatni ishlating.
