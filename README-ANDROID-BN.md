# Giv-D-Glory Android wrapper (পরীক্ষামূলক)

এই প্রজেক্টটি দেওয়া ZIP-এর Python `aiohttp` backend এবং HTML templates-কে Android WebView-এর মধ্যে চালানোর একটি স্থানীয় (127.0.0.1) wrapper। Railway/বাহ্যিক hosting URL ব্যবহার করার জন্য এটি বানানো হয়নি।

## APK বানানো
1. পুরো `GivDGlory-Android` ফোল্ডারটি GitHub repository-তে upload করুন।
2. GitHub Actions চালু করে Android build workflow যোগ করুন অথবা Android Studio-তে ফোল্ডারটি খুলে Gradle sync করুন।
3. Android Studio থেকে Build > Build Bundle(s) / APK(s) > Build APK(s) নির্বাচন করুন।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
এটি একটি প্রাথমিক packaging scaffold, পরীক্ষিত/প্রকাশযোগ্য APK নয়। মূল প্রজেক্টটি Python server ও নেটওয়ার্ক-নির্ভর automation ব্যবহার করে। Chaquopy-তে `aiohttp`, `pycryptodome`, protobuf এবং বিশেষত native/third-party dependencies Android ABI-তে resolve/build না হলে APK build বা runtime ব্যর্থ হতে পারে। Android-এ background execution, file persistence, network protocol এবং target game's terms/compliance-ও আলাদাভাবে পরীক্ষা করতে হবে। Build সফল হয়েছে বলে এখানে দাবি করা হচ্ছে না।

মূল UI templates, assets, backend ও protobuf modules অন্তর্ভুক্ত আছে। Server শুধু ফোনের localhost-এ bind করা হয়েছে।
