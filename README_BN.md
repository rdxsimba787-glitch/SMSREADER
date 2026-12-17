# SMS READER (Java) – চালানোর নিয়ম
Package: `com.ishan.sms` • এটা সম্পূর্ণ তৈরি Android Studio প্রজেক্ট, নতুন করে প্রজেক্ট বানাতে হবে না।

## ফোনে ইনস্টল (সহজ উপায়)
1. জিপটা Extract করুন (যেমন `D:\SMSREADER`)।
2. Android Studio খুলুন → **Open** → `SMSREADER` ফোল্ডারটা বেছে নিন (ভেতরের `app` ফোল্ডার নয়, যেখানে `settings.gradle` আছে সেটা)।
3. "Trust Project" এলে Trust করুন। নিচে Gradle Sync শেষ হওয়া পর্যন্ত অপেক্ষা করুন (প্রথমবার ইন্টারনেট লাগবে, ৫–১৫ মিনিট লাগতে পারে)।
4. ফোনে Settings → Developer options → **USB debugging** চালু করে USB দিয়ে কম্পিউটারে লাগান।
5. উপরের সবুজ ▶ **Run** বাটন চাপুন। অ্যাপ ফোনে ইনস্টল হয়ে খুলবে।

## APK ফাইল বানাতে
Build → Build Bundle(s) / APK(s) → **Build APK(s)**। ফাইল পাবেন `app\build\outputs\apk\debug\app-debug.apk`। ফোনে পাঠিয়ে ইনস্টল করা যায়।

## সমস্যা হলে
- "Gradle sync failed" লিখলে Build ট্যাবের লাল লেখার স্ক্রিনশট দিন।
- "Upgrade Android Gradle Plugin" জানালা এলে **Remind me later** বা **Don't ask again** দিন।
- Gradle wrapper নিয়ে অভিযোগ করলে File → Settings → Build, Execution, Deployment → Gradle-এ "Use Gradle from" থেকে **'gradle-wrapper.properties' file** বেছে নিন।
- JDK নিয়ে অভিযোগ করলে ওই একই Gradle পেজে **Gradle JDK**-তে jbr-17 বা তার ওপরের সংস্করণ বেছে নিন।

## অ্যাপ ব্যবহার
প্রজেক্ট যোগ করুন (নাম, Database URL, Reader Key) → পারমিশন দিন। একাধিক প্রজেক্টের জন্য সেটিংস → প্রজেক্টসমূহ।

## "Powered by Ishan" সুরক্ষা
লেখাটা এনক্রিপ্টেড (`Brand.java`)। রিলিজ APK বানিয়ে নিজের keystore দিয়ে সাইন করে তার SHA-256 `Brand.java`-এর `CERT`-এ বসালে অন্য কেউ APK আবার সাইন করলে অ্যাপ চলবে না।

## v1.1 পরিবর্তন
- **নতুন iOS-স্টাইল ডিজাইন**: ক্লিন সাদা কার্ড, বড় টাইটেল, iOS নীল/সবুজ রঙ, স্বচ্ছ (frosted) নিচের বার, iOS-স্টাইল সুইচ ও সেগমেন্ট চিপ। Android 12+ ফোনে ডায়ালগের পেছনে আসল ব্লার।
- **SMS মিস হওয়ার ফিক্স** (Infinix / Samsung):
  1. SIM স্লট অজানা থাকলে আগে প্রজেক্টের SIM-ফিল্টার SMS বাদ দিত — এখন আর বাদ যায় না।
  2. ব্রডকাস্ট মিস হলে সিস্টেম ইনবক্স (bKash/Nagad/Rocket) স্ক্যান করে হারানো SMS তুলে আনে (READ_SMS লাগে) — প্রতি সিঙ্কে, SMS ডাটাবেস বদলালে, এবং অ্যাপ খুললে।
  3. NBSP / বাংলা সংখ্যা / অদৃশ্য ক্যারেক্টার থাকলেও পার্স হয়।
  4. লোকাল ফাইল এখন নিরাপদভাবে (temp → rename) সেভ হয়।
  5. রিসিভার আর লম্বা সিঙ্কে আটকে থাকে না।
- সেটিংসে "সব পারমিশন একসাথে দিন" চাপলে SMS পড়া + ফোন স্টেট পারমিশনও চাইবে — এগুলো দিন।
