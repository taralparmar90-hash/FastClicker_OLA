package x;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.R;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class va0 implements fq0 {
    public static volatile cb i;
    public static boolean j;
    public static final String[] f = new String[0];
    public static final String[] g = {"rapido", "ola", "uber", "porter"};
    public static final String[] h = {"com.rapido.rider", "com.olacabs.oladriver", "com.ubercab.driver", "com.theporter.android.driverapp"};
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final String[] l = {"Show notifications", "सूचनाएं दिखाएं", "বিজ্ঞপ্তিগুলি দেখান", "அறிவிப்புகளைக் காட்டு", "నోటిఫికేషన్లను చూపండి", "सूचना दर्शवा", "નોટિફિકેશન બતાવો", "ಅಧಿಸೂಚನೆಗಳನ್ನು ತೋರಿಸಿ", "അറിയിപ്പുകൾ കാണിക്കുക", "ਸੂਚਨਾਵਾਂ  ਦਿਖਾਓ", "ବିଜ୍ଞପ୍ତି ଦେଖାନ୍ତୁ", "اطلاعات دکھائیں"};
    public static final String[] m = {"Allow display over other apps", "Display over other apps", "दूसरे ऐप्लिकेशन के ऊपर दिखने की अनुमति दें", "दूसरे ऐप्लिकेशन के ऊपर दिखाएं", "অন্য অ্যাপের উপর দেখানোর অনুমতি দিন", "অন্য অ্যাপের উপরে দেখানো", "பிற ஆப்ஸின் மேலே காட்டுவதை அனுமதி", "பிற ஆப்ஸின் மேலே காட்டுதல்", "ఇతర యాప్ల ఎగువున కనిపించడానికి అనుమతించండి", "ఇతర యాప్ల ఎగువున ప్రదర్శించండి", "इतर अॅप्सच्या वर प्रदर्शित करू द्या", "इतर अॅप्सच्या वर प्रदर्शित करा", "અન્ય ઍપની ઉપર ડિસ્પ્લે કરવાની મંજૂરી આપો", "અન્ય ઍપની ઉપર ડિસ્પ્લે કરો", "ಇತರ ಆ್ಯಪ್ ಮೇಲೆ ಡಿಸ್ಪ್ಲೇ ಮಾಡಲು ಅನುಮತಿಸಿ", "ಇತರ ಆ್ಯಪ್ಗಳ ಮೇಲೆ ಪ್ರದರ್ಶಿಸಿ", "മറ്റ് ആപ്പുകൾക്ക് മീതെ പ്രദർശിപ്പിക്കാൻ അനുവദിക്കൂ", "മറ്റ് ആപ്പുകൾക്ക് മുകളിൽ പ്രദർശിപ്പിക്കുക", "ਦੂਜੀਆਂ ਐਪਾਂ ਦੇ ਉੱਤੇ ਦਿਖਾਉਣ ਨੂੰ ਆਗਿਆ ਦਿਓ", "ਦੂਜੀਆਂ ਐਪਾਂ ਦੇ ਉੱਤੇ ਦਿਖਾਉਣਾ", "ଅନ୍ୟ ଆପ୍ଗୁଡ଼ିକ ଉପରେ ଦେଖାଇବାକୁ ଅନୁମତି ଦିଅନ୍ତୁ", "ଅନ୍ୟ ଆପ୍ଗୁଡ଼ିକ ଉପରେ ଦେଖାନ୍ତୁ", "دیگر ایپس پر ڈسپلے کی اجازت دیں", "دیگر ایپس پر ڈسپلے کریں"};
    public static final String[] n = {"Allow setting alarms and reminders", "Alarms and reminders", "अलार्म और रिमाइंडर सेट करने की अनुमति दें", "अलार्म और रिमाइंडर", "অ্যালার্ম এবং রিমাইন্ডার সেট করার অনুমতি দিন", "অ্যালার্ম এবং রিমাইন্ডার", "அலாரங்கள் & நினைவூட்டல்களை அமைக்க அனுமதித்தல்", "அலாரங்களும் நினைவூட்டல்களும்", "అలారాలు, రిమైండర్లను సెట్ చేయడానికి అనుమతించండి", "అలారాలు, రిమైండర్లు", "अलार्म आणि रिमाइंडर सेट करण्याची अनुमती द्या", "अलार्म आणि रिमाइंडर", "અલાર્મ અને રિમાઇન્ડરના સેટિંગની મંજૂરી આપો", "અલાર્મ અને રિમાઇન્ડર", "ಅಲಾರಂಗಳು ಮತ್ತು ರಿಮೈಂಡರ್ಗಳನ್ನು ಹೊಂದಿಸಲು ಅನುಮತಿಸಿ", "ಅಲಾರಾಮ್ಗಳು ಮತ್ತು ರಿಮೈಂಡರ್ಗಳು", "അലാറവും റിമെെൻഡറും സജ്ജീകരിക്കാൻ അനുവദിക്കുക", "അലാറങ്ങളും റിമെെൻഡറുകളും", "ਅਲਾਰਮ ਅਤੇ ਰਿਮਾਈਂਡਰ ਸੈੱਟ ਕਰਨ ਦੀ ਆਗਿਆ ਦਿਓ", "ਅਲਾਰਮ ਅਤੇ ਰਿਮਾਈਂਡਰ", "ଆଲାରାମ ଓ ରିମାଇଣ୍ଡରଗୁଡ଼ିକ ସେଟ କରିବାକୁ ଅନୁମତି ଦିଅନ୍ତୁ", "ଆଲାରାମ୍ ଏବଂ ରିମାଇଣ୍ଡରଗୁଡ଼ିକ", "الارمز اور یاد دہانیاں سیٹ کرنے کی اجازت دیں", "الارمز اور یاد دہانیاں"};
    public static final String[] o = {"Allow from this source", "इस सोर्स से अनुमति दें", "এই উৎস থেকে আসা অ্যাপগুলিকে অনুমতি দিন", "இந்த மூலத்திலிருந்து அனுமதி", "ఈ సోర్స్ నుండి అనుమతించండి", "या स्रोतातून परवानगी द्या", "આ સૉર્સ તરફથી હોય તો મંજૂરી આપો", "ಈ ಮೂಲದಿಂದ ಅನುಮತಿಸಿ", "ഈ ഉറവിടത്തിൽ നിന്ന് അനുവദിക്കുക", "ਇਸ ਸਰੋਤ ਤੋਂ ਆਗਿਆ ਦਿਓ", "ଏହି ସୋର୍ସରୁ ଅନୁମତି ଦିଅନ୍ତୁ", "اس ماخذ کو اجازت دیں"};
    public static final String[] p = {"Unrestricted", "बैटरी के इस्तेमाल पर कोई पाबंदी नहीं", "সীমিত নয়", "கட்டுப்பாடற்ற பேட்டரி", "అపరిమిత", "कोणताही प्रतिबंध नाही", "અમર્યાદિત", "ಮಿತಿ ಇಲ್ಲದ್ದು", "നിയന്ത്രണമില്ലാത്തത്", "ਅਣ-ਪ੍ਰਤਿਬੰਧਿਤ", "ଅପ୍ରତିବନ୍ଧିତ", "(پابندی کے بغیر)"};
    public static final String[] q = {"Allow background usage", "बैकग्राउंड में ऐप्लिकेशन के चलने की सुविधा चालू करें", "ব্যাকগ্রাউন্ডে চলার জন্য অনুমতি দিন", "பின்னணி உபயோகத்தை அனுமதித்தல்", "బ్యాక్గ్రౌండ్ వినియోగాన్ని అనుమతించండి", "बॅकग्राउंडमधील वापराला अनुमती द्या", "બૅકગ્રાઉન્ડમાં ઉપયોગ કરવાની મંજૂરી આપો", "ಹಿನ್ನೆಲೆ ಬಳಕೆಯನ್ನು ಅನುಮತಿಸಿ", "പശ്ചാത്തലത്തിലെ ഉപയോഗം അനുവദിക്കുക", "ਬੈਕਗ੍ਰਾਊਂਡ ਵਿੱਚ ਵਰਤੋਂ ਕਰਨ ਦੀ ਆਗਿਆ ਦਿਓ", "ପୃଷ୍ଠପଟରେ ବ୍ୟବହାର କରିବାକୁ ଅନୁମତି ଦିଅନ୍ତୁ", "پس منظر کے استعمال کی اجازت دیں"};
    public static final String[] r = {"Don't optimize", "ऑप्टिमाइज़ ना करें", "অপ্টিমাইজ করবেন না", "மேம்படுத்த வேண்டாம்", "ఆప్టిమైజ్ చేయవద్దు", "ऑप्टिमाइझ करू नका", "ઓપ્ટિમાઇઝ કરશો નહીં", "ಆಪ್ಟಿಮೈಸ್ ಮಾಡಬೇಡಿ", "ഓപ്റ്റിമൈസ് ചെയ്യരുത്", "ਅਨੁਕੂਲਿਤ ਨਾ ਕਰੋ", "ଅନୁକୁଳ କରନାହିଁ", "بہترین مت بنائیں"};
    public static final String[] s = {"Pause app activity if unused", "Remove permissions, delete temporary files, and stop notifications", "इस्तेमाल न होने पर, ऐप की गतिविधि रोकें", "ऐप्लिकेशन की अनुमतियां हटाएं, डिवाइस में कुछ समय के लिए रहने वाली फ़ाइलें मिटाएं, और सूचनाएं रोकें", "ব্যবহার না হলে অ্যাপ অ্যাক্টিভিটি পজ করুন", "অনুমতি সরান, অস্থায়ী ফাইল মুছুন এবং বিজ্ঞপ্তি বন্ধ করুন", "செயலில் இல்லாதபோது ஆப்ஸை இடைநிறுத்துதல்", "அனுமதிகளை அகற்றும், தற்காலிக ஃபைல்களை நீக்கும், அறிவிப்புகளை நிறுத்தும்", "యాప్ను ఉపయోగించకపోతే దాని యాక్టివిటీని పాజ్ చేయండి", "అనుమతులను తీసివేయండి, తాత్కాలిక ఫైళ్లను తొలగించండి, అలాగే నోటిఫికేషన్లను ఆపివేయండి", "न वापरल्यास अॅप अॅक्टिव्हिटी थांबवा", "परवानग्या काढून टाका, तात्पुरत्या फाइल हटवा आणि सूचना थांबवा", "ઉપયોગ ન થવા પર, ઍપ ઍક્ટિવિટી થોભાવો", "પરવાનગીઓ કાઢી નાખો, હંગામી ફાઇલો ડિલીટ કરો અને નોટિફિકેશન બંધ કરો", "ಬಳಸದಿದ್ದರೆ, ಆ್ಯಪ್ನ ಚಟುವಟಿಕೆಯನ್ನು ವಿರಾಮಗೊಳಿಸಿ", "ಅನುಮತಿಗಳನ್ನು ತೆಗೆದುಹಾಕಿ, ತಾತ್ಕಾಲಿಕ ಫೈಲ್ಗಳನ್ನು ಅಳಿಸಿ ಹಾಗೂ ಅಧಿಸೂಚನೆಗಳನ್ನು ನಿಲ್ಲಿಸಿ", "ഉപയോഗിച്ചിട്ടില്ലെങ്കിൽ ആപ്പ് ആക്റ്റിവിറ്റി പോസ് ചെയ്യുക", "അനുമതികൾ നീക്കം ചെയ്യുക, താൽക്കാലിക ഫയലുകൾ ഇല്ലാതാക്കുക, അറിയിപ്പുകൾ നിർത്തുക", "ਵਰਤੋਂ ਵਿੱਚ ਨਾ ਹੋਣ 'ਤੇ, ਐਪ ਸਰਗਰਮੀ ਰੋਕੋ", "ਇਜਾਜ਼ਤਾਂ ਹਟਾਓ, ਅਸਥਾਈ ਫ਼ਾਈਲਾਂ ਮਿਟਾਓ ਅਤੇ ਸੂਚਨਾਵਾਂ ਬੰਦ ਕਰੋ", "ବ୍ୟବହାର ହେଉନଥିଲେ ଆପ କାର୍ଯ୍ୟକଳାପ ବିରତ କରନ୍ତୁ", "ଅନୁମତିଗୁଡ଼ିକୁ କାଢ଼ି ଦିଅନ୍ତୁ, ଅସ୍ଥାୟୀ ଫାଇଲଗୁଡ଼ିକୁ ଡିଲିଟ କରନ୍ତୁ ଏବଂ ବିଜ୍ଞପ୍ତିଗୁଡ଼ିକୁ ବନ୍ଦ କରନ୍ତୁ", "غیر استعمال شدہ ہو تو ایپ سرگرمی روکیں", "اجازتیں ہٹائیں، عارضی فائلز حذف کریں اور اطلاعات موقوف کریں"};
    public static final String[] t = {"Allow", "अनुमति दें", "অনুমতি দিন", "அனுமதி", "అనుమతించండి", "अनुमती द्या", "મંજૂરી આપો", "ಅನುಮತಿಸಿ", "അനുവദിക്കുക", "ਆਗਿਆ ਦਿਓ", "ଅନୁମତି ଦିଅନ୍ତୁ", "اجازت دیں"};
    public static final String[] u = {"OK", "ठीक है", "ঠিক আছে", "சரி", "సరే", "ठीक", "ઓકે", "ಸರಿ", "ശരി", "ਠੀਕ ਹੈ", "ଠିକ ଅଛି", "ٹھیک ہے"};
    public static final boolean[] v = new boolean[3];
    public static final String[][] w = {new String[]{"Upgrade your everyday drive", "A simpler connection. A dedicated Pro device.", "Why choose Pro?", "With the compatible Pro device connected, the device-input flow does not require Shizuku or Developer Options. Keep the required app accessibility and USB permissions enabled. No Wi-Fi pairing is needed for the USB device.", "Everything in one kit", "Pro device • USB data cable • OTG adapter\n1 month of app-plan access included. Confirm supported phone, platforms and connector with the admin before booking.", "One purchase. Clear pricing.", "₹1,499 for the kit. No recurring device rental or device subscription. The included app plan lasts 1 month; later app-plan renewals are separate. Keep your device for continued use with a compatible active plan.", "Made for life on the road", "A USB connection reduces dependence on a wireless shell connection when travelling. The team reports testing its features; actual speed and compatibility depend on the phone and permissions. No guaranteed ride acceptance.", "Reserve your Pro kit", "Limited batch: 10 devices stated available. Admin confirms current stock, payment and dispatch. Estimated delivery: 3–4 days after dispatch, subject to location and courier.", "Full name", "Registered mobile", "Delivery address", "6-digit PIN code", "Book now • Contact admin", "Your details are shared only when you send the booking message in WhatsApp."}, new String[]{"अपनी ड्राइव को दें Pro अपग्रेड", "आसान कनेक्शन। आपका अपना Pro डिवाइस।", "Pro क्यों चुनें?", "Compatible Pro डिवाइस जुड़ा हो तो device-input के लिए Shizuku या Developer Options की जरूरत नहीं। जरूरी Accessibility और USB permissions ON रखें। USB डिवाइस के लिए Wi-Fi pairing नहीं चाहिए।", "एक किट में सब कुछ", "Pro डिवाइस • USB डेटा केबल • OTG अडैप्टर\n1 महीने का app plan शामिल। बुकिंग से पहले फोन, प्लेटफॉर्म और connector की compatibility admin से confirm करें।", "एक खरीद। साफ कीमत।", "किट ₹1,499। डिवाइस का कोई monthly किराया या subscription नहीं। साथ मिला app plan 1 महीने का है; आगे app-plan renewal अलग होगा। Compatible active plan के साथ डिवाइस आगे भी इस्तेमाल करें।", "सफर में आसान कनेक्शन", "USB डिवाइस दूर सफर में wireless shell connection पर निर्भरता कम करता है। टीम ने features test करने की जानकारी दी है; speed फोन और permissions पर निर्भर है। हर ride मिलने की guarantee नहीं।", "अपनी Pro किट बुक करें", "सीमित batch: बताई गई उपलब्धता 10 डिवाइस। ताजा stock, payment और dispatch admin confirm करेगा। Dispatch के बाद अनुमानित delivery 3–4 दिन; जगह और courier पर निर्भर।", "पूरा नाम", "Registered मोबाइल", "पूरा delivery पता", "6 अंकों का PIN code", "Book now • Admin से संपर्क", "आपके details WhatsApp में booking message भेजने पर ही share होंगे।"}, new String[]{"உங்கள் பயணத்திற்கு Pro மேம்பாடு", "எளிய இணைப்பு. உங்களுக்கான Pro சாதனம்.", "Pro ஏன்?", "இணக்கமான Pro சாதனம் இணைந்திருக்கும்போது device-inputக்கு Shizuku அல்லது Developer Options தேவையில்லை. தேவையான Accessibility மற்றும் USB அனுமதிகளை இயக்கவும். USB சாதனத்திற்கு Wi-Fi pairing தேவையில்லை.", "ஒரே தொகுப்பில் அனைத்தும்", "Pro சாதனம் • USB data cable • OTG adapter\n1 மாத app plan உட்பட. முன்பதிவுக்கு முன் phone, platforms மற்றும் connector இணக்கத்தை admin உடன் உறுதிசெய்யவும்.", "ஒருமுறை வாங்குதல். தெளிவான விலை.", "தொகுப்பு ₹1,499. சாதனத்திற்கு மாத வாடகை அல்லது subscription இல்லை. சேர்க்கப்பட்ட app plan 1 மாதம்; அடுத்த app-plan renewal தனியாகும். இணக்கமான active plan உடன் சாதனத்தை தொடர்ந்து பயன்படுத்தலாம்.", "பயணத்தில் எளிய இணைப்பு", "USB இணைப்பு wireless shell இணைப்பின் சார்பைக் குறைக்கிறது. அம்சங்களைச் சோதித்ததாக குழு தெரிவித்துள்ளது; வேகம் phone மற்றும் permissionsஐ பொறுத்தது. ஒவ்வொரு rideஐயும் பெற உறுதி இல்லை.", "Pro தொகுப்பை முன்பதிவு செய்யுங்கள்", "வரையறுக்கப்பட்ட தொகுப்பு: தெரிவிக்கப்பட்ட இருப்பு 10 சாதனங்கள். தற்போதைய stock, payment, dispatchஐ admin உறுதிசெய்வார். Dispatchக்கு பின் மதிப்பிடப்பட்ட delivery 3–4 நாட்கள்; இடம் மற்றும் courierஐ பொறுத்தது.", "முழுப் பெயர்", "பதிவு செய்த மொபைல்", "விநியோக முகவரி", "6 இலக்க PIN code", "முன்பதிவு • Admin தொடர்பு", "WhatsApp booking messageஐ அனுப்பும்போது மட்டுமே உங்கள் விவரங்கள் பகிரப்படும்."}, new String[]{"మీ ప్రయాణానికి Pro అప్\u200cగ్రేడ్", "సులభమైన కనెక్షన్. మీ సొంత Pro పరికరం.", "Pro ఎందుకు?", "అనుకూల Pro పరికరం కనెక్ట్ అయితే device-input కోసం Shizuku లేదా Developer Options అవసరం లేదు. అవసరమైన Accessibility, USB permissions ON ఉంచండి. USB పరికరానికి Wi-Fi pairing అవసరం లేదు.", "ఒకే కిట్\u200cలో అన్నీ", "Pro పరికరం • USB data cable • OTG adapter\n1 నెల app plan కలదు. బుకింగ్ ముందు phone, platforms, connector compatibilityని adminతో నిర్ధారించండి.", "ఒకసారి కొనుగోలు. స్పష్టమైన ధర.", "కిట్ ₹1,499. పరికరానికి నెలవారీ అద్దె లేదా subscription లేదు. కలిపిన app plan 1 నెల; తరువాత app-plan renewal వేరు. అనుకూల active planతో పరికరాన్ని కొనసాగించి వాడవచ్చు.", "ప్రయాణంలో సులభమైన కనెక్షన్", "USB కనెక్షన్ wireless shellపై ఆధారాన్ని తగ్గిస్తుంది. ఫీచర్లు పరీక్షించినట్లు టీమ్ తెలిపింది; వేగం phone, permissionsపై ఆధారపడుతుంది. ప్రతి ride acceptanceకి హామీ లేదు.", "మీ Pro కిట్ బుక్ చేయండి", "పరిమిత batch: తెలిపిన అందుబాటు 10 పరికరాలు. ప్రస్తుత stock, payment, dispatchని admin నిర్ధారిస్తారు. Dispatch తరువాత అంచనా delivery 3–4 రోజులు; ప్రాంతం, courierపై ఆధారపడుతుంది.", "పూర్తి పేరు", "Registered మొబైల్", "Delivery చిరునామా", "6 అంకెల PIN code", "బుక్ చేయండి • Admin సంప్రదించండి", "WhatsApp booking message పంపినప్పుడు మాత్రమే మీ వివరాలు share అవుతాయి."}, new String[]{"तुमच्या ड्राइव्हला द्या Pro अपग्रेड", "सोपे कनेक्शन. तुमचे स्वतःचे Pro डिव्हाइस.", "Pro का निवडावे?", "Compatible Pro डिव्हाइस जोडले असताना device-input साठी Shizuku किंवा Developer Options लागत नाहीत. आवश्यक Accessibility आणि USB permissions ON ठेवा. USB डिव्हाइससाठी Wi-Fi pairing नको.", "एका किटमध्ये सर्व काही", "Pro डिव्हाइस • USB डेटा केबल • OTG अडॅप्टर\n1 महिन्याचा app plan समाविष्ट. बुकिंगपूर्वी फोन, platforms आणि connector compatibility adminकडून तपासा.", "एक खरेदी. स्पष्ट किंमत.", "किट ₹1,499. डिव्हाइसचे मासिक भाडे किंवा subscription नाही. समाविष्ट app plan 1 महिन्याचा; पुढील app-plan renewal वेगळा. Compatible active planसह डिव्हाइस पुढेही वापरा.", "प्रवासात सोपे कनेक्शन", "USB कनेक्शनमुळे wireless shellवर अवलंबून राहणे कमी होते. टीमने features test केल्याचे सांगितले आहे; speed फोन आणि permissionsवर अवलंबून. प्रत्येक ride मिळण्याची हमी नाही.", "तुमची Pro किट बुक करा", "मर्यादित batch: सांगितलेला stock 10 डिव्हाइस. सध्याचा stock, payment व dispatch admin निश्चित करेल. Dispatchनंतर अंदाजे delivery 3–4 दिवस; ठिकाण व courierनुसार.", "पूर्ण नाव", "Registered मोबाइल", "पूर्ण delivery पत्ता", "6 अंकी PIN code", "Book now • Admin संपर्क", "WhatsApp booking message पाठवल्यावरच तुमचे details share होतील."}};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f54x = {R.attr.colorPrimary};
    public static final int[] y = {R.attr.colorPrimaryVariant};

    public static int A(gn0 gn0Var) {
        m80 m80Var = gn0Var.b;
        return (m80Var.a >= 0.0f ? 1 : 0) + (m80Var.b >= 0.0f ? 1 : 0) + (!((String) m80Var.c).isEmpty() ? 1 : 0) + (!((String) m80Var.d).isEmpty() ? 1 : 0);
    }

    public static boolean B(CharSequence charSequence, String str) {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        if (ua0Var != null && ua0Var.e.length != 0 && charSequence != null) {
            String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
            for (String str2 : ua0Var.e) {
                if (lowerCase.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean C(float f2, float f3, float f4) {
        return P(f2) && P(f3) && Math.abs(f2 - f3) > f4;
    }

    public static String[] D() {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get("rapido");
        String[] strArr = ua0Var != null ? (String[]) ua0Var.i.get("accept") : null;
        return strArr == null ? f : strArr;
    }

    public static int E(Activity activity, int i2) {
        return Math.round(i2 * activity.getResources().getDisplayMetrics().density);
    }

    public static final boolean F(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static boolean G(String str) {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        return ua0Var != null && ua0Var.a && ua0Var.j;
    }

    public static boolean H(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        String strTrim = charSequence.toString().trim();
        return "Reject".equalsIgnoreCase(strTrim) || "Decline".equalsIgnoreCase(strTrim) || "Reject ride".equalsIgnoreCase(strTrim) || "Decline ride".equalsIgnoreCase(strTrim) || "Reject request".equalsIgnoreCase(strTrim) || "Decline request".equalsIgnoreCase(strTrim);
    }

    public static gn0 I(ArrayList arrayList, List list, on0 on0Var, on0 on0Var2, int i2, h20 h20Var) {
        gn0 gn0Var;
        gn0 gn0VarD0;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!on0Var2.d()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fn0 fn0Var = (fn0) it.next();
            if (fn0Var != null && (i4 = fn0Var.d) > (i3 = fn0Var.b) && (i6 = fn0Var.e) > (i5 = fn0Var.c)) {
                String str = fn0Var.a;
                if (!str.isEmpty()) {
                    if (hashSet.add(str.toLowerCase(Locale.ROOT) + "|" + i3 + "|" + i5 + "|" + i4 + "|" + i6)) {
                        arrayList2.add(fn0Var);
                    }
                }
            }
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            gn0Var = null;
            while (it2.hasNext()) {
                on0 on0Var3 = (on0) it2.next();
                if (on0Var3 != null && on0Var3.a(on0Var2) && on0Var3.d() && (i2 <= 0 || on0Var3.c() <= Math.round(i2 * 0.9f))) {
                    gn0 gn0VarD1 = d0(arrayList2, on0Var3, on0Var2, h20Var);
                    if (gn0VarD1 == null) {
                        continue;
                    } else {
                        if (!y(gn0Var, gn0VarD1)) {
                            return null;
                        }
                        if (gn0Var == null || A(gn0VarD1) > A(gn0Var)) {
                            gn0Var = gn0VarD1;
                        }
                        if (A(gn0Var) == 4) {
                            return gn0Var;
                        }
                    }
                }
            }
        } else {
            gn0Var = null;
        }
        on0 on0VarK = k(on0Var, on0Var2, i2);
        if (on0VarK == null || (gn0VarD0 = d0(arrayList2, on0VarK, on0Var2, h20Var)) == null) {
            return gn0Var;
        }
        if (y(gn0Var, gn0VarD0)) {
            return (gn0Var == null || A(gn0VarD0) > A(gn0Var)) ? gn0VarD0 : gn0Var;
        }
        return null;
    }

    public static qu K(ht htVar) {
        return new qu(htVar, ((xp0) htVar).e());
    }

    public static boolean L(String str, String str2) {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        return (ua0Var == null || str2 == null || !ua0Var.f.contains(str2)) ? false : true;
    }

    public static on0 M(on0 on0Var, on0 on0Var2) {
        int i2;
        int i3;
        int i4;
        if (!on0Var.d() || !on0Var2.d()) {
            return null;
        }
        int i5 = on0Var2.a;
        int i6 = on0Var2.c;
        int i7 = (i5 + i6) / 2;
        int i8 = on0Var2.b;
        int i9 = on0Var2.d;
        int i10 = (i8 + i9) / 2;
        int i11 = on0Var.a;
        if (i7 < i11 || i7 > (i2 = on0Var.c) || i10 < (i3 = on0Var.b) || i10 > (i4 = on0Var.d)) {
            return null;
        }
        return new on0(Math.min(i11, i5), Math.min(i3, i8), Math.max(i2, i6), Math.max(i4, i9));
    }

    public static boolean N(CharSequence charSequence) {
        return charSequence != null && ("com.ubercab.driver".contentEquals(charSequence) || "com.ubercab.partner".contentEquals(charSequence));
    }

    public static String[] O(String[]... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String[] strArr2 : strArr) {
            for (String str : strArr2) {
                if (str != null && !str.isEmpty()) {
                    linkedHashSet.add(str);
                }
            }
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public static boolean P(float f2) {
        return Float.isFinite(f2) && f2 >= 0.0f;
    }

    public static List Q(ArrayList arrayList, on0 on0Var, on0 on0Var2, int i2, CharSequence charSequence, boolean z) {
        if (!en0.b(charSequence) || arrayList.size() >= 512 || !on0Var.a(on0Var2)) {
            return R(arrayList, on0Var, on0Var2, i2, z);
        }
        String strTrim = oo0.r(charSequence).trim();
        String str = strTrim.toLowerCase(Locale.ROOT).split("[ ,.!]", 2)[0];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fn0 fn0Var = (fn0) it.next();
            if (fn0Var != null) {
                String str2 = fn0Var.a;
                if (en0.b(str2) && str.equals(oo0.r(str2).trim().toLowerCase(Locale.ROOT).split("[ ,.!]", 2)[0]) && on0Var2.b(fn0Var)) {
                    return R(arrayList, on0Var, on0Var2, i2, z);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.add(new fn0(strTrim, on0Var2.a, on0Var2.b, on0Var2.c, on0Var2.d));
        return R(arrayList2, on0Var, on0Var2, i2, z);
    }

    public static List R(ArrayList arrayList, on0 on0Var, on0 on0Var2, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (arrayList.size() > 512 || !on0Var.a(on0Var2)) {
            return Collections.emptyList();
        }
        if (i2 > 0 && on0Var.c() > Math.round(i2 * 0.9f) && (on0Var = k(on0Var, on0Var2, i2)) == null) {
            return Collections.emptyList();
        }
        gn0 gn0VarI = I(arrayList, Collections.singletonList(on0Var), on0Var, on0Var2, i2, new h20(8));
        if (gn0VarI != null) {
            m80 m80Var = gn0VarI.b;
            if (!z || (m80Var.a >= 0.0f && m80Var.b >= 0.0f && !((String) m80Var.c).isEmpty() && !((String) m80Var.d).isEmpty())) {
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fn0 fn0Var = (fn0) it.next();
                    if (fn0Var != null && on0Var.b(fn0Var) && (i5 = fn0Var.d) > (i4 = fn0Var.b) && (i7 = fn0Var.e) > (i6 = fn0Var.c)) {
                        if (hashSet.add(i4 + "|" + i6 + "|" + i5 + "|" + i7 + "|" + fn0Var.a)) {
                            arrayList2.add(fn0Var);
                        }
                    }
                }
                arrayList2.sort(Comparator.comparingInt(new fa(3)).thenComparingInt(new fa(4)));
                ArrayList arrayList3 = new ArrayList();
                for (int i8 = 0; i8 < arrayList2.size(); i8 = i3) {
                    i3 = i8 + 1;
                    int i9 = ((fn0) arrayList2.get(i8)).c;
                    while (i3 < arrayList2.size() && ((fn0) arrayList2.get(i3)).c - i9 <= 12) {
                        i3++;
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2.subList(i8, i3));
                    arrayList4.sort(Comparator.comparingInt(new fa(5)));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((fn0) it2.next()).a);
                    }
                }
                if (z && vt.C(arrayList3)) {
                    return Collections.emptyList();
                }
                m80 m80VarB = ln0.b(arrayList3, true, true);
                return (Math.abs(hn0.a(arrayList3) - gn0VarI.a) > 0.01f || Math.abs(m80VarB.a - m80Var.a) > 0.001f || Math.abs(m80VarB.b - m80Var.b) > 0.001f || !((String) m80VarB.c).equals((String) m80Var.c) || !((String) m80VarB.d).equals((String) m80Var.d)) ? Collections.emptyList() : arrayList3;
            }
        }
        return Collections.emptyList();
    }

    public static synchronized void S(SharedPreferences sharedPreferences) {
        if (j) {
            return;
        }
        j = true;
        String string = sharedPreferences.getString("verifiedEngineConfigV1", "");
        if (!string.isEmpty()) {
            try {
                i = c0(new JSONObject(string));
            } catch (Exception unused) {
            }
        }
    }

    public static boolean T(CharSequence charSequence, CharSequence charSequence2) {
        return s(charSequence, charSequence2) >= 0;
    }

    public static int U(String str, String str2, String str3) {
        ak[] akVarArr;
        boolean zStartsWith;
        if (str3.isEmpty()) {
            return -1;
        }
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        if (ua0Var == null || !ua0Var.a || (akVarArr = (ak[]) ua0Var.g.get(str2)) == null) {
            return -1;
        }
        for (int i2 = 0; i2 < akVarArr.length; i2++) {
            ak akVar = akVarArr[i2];
            akVar.getClass();
            if (!str3.isEmpty()) {
                String str4 = akVar.b;
                char c = akVar.a;
                if (c == '=') {
                    zStartsWith = str3.equals(str4);
                } else if (c == '*') {
                    zStartsWith = str3.contains(str4);
                } else {
                    if (c != '^') {
                        for (String[] strArr : akVar.c) {
                            int length = strArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    if (!str3.contains(strArr[i3])) {
                                        i3++;
                                    }
                                }
                            }
                        }
                        return i2;
                    }
                    zStartsWith = str3.startsWith(str4);
                }
                if (zStartsWith) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public static String V(double d) {
        return (!Double.isFinite(d) || d <= 0.0d) ? "--" : BigDecimal.valueOf(d).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }

    public static TypedArray W(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        t(context, attributeSet, i2, i3);
        v(context, attributeSet, iArr, i2, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
    }

    public static z1 X(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        t(context, attributeSet, i2, i3);
        v(context, attributeSet, iArr, i2, i3, iArr2);
        return new z1(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    public static cb c0(JSONObject jSONObject) throws JSONException {
        int i2 = 0;
        if (jSONObject.optInt("schemaVersion", 0) != 1) {
            throw new IllegalArgumentException("schema");
        }
        long j2 = jSONObject.getLong("revision");
        if (j2 < 0) {
            throw new IllegalArgumentException("revision");
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("platforms");
        if (jSONObject2.length() != 4) {
            throw new IllegalArgumentException("platforms");
        }
        HashMap map = new HashMap();
        int i3 = 0;
        for (int i4 = 4; i3 < i4; i4 = 4) {
            String[] strArr = g;
            JSONObject jSONObject3 = jSONObject2.getJSONObject(strArr[i3]);
            if (!(jSONObject3.get("enabled") instanceof Boolean)) {
                throw new IllegalArgumentException("enabled");
            }
            JSONArray jSONArray = jSONObject3.getJSONArray("acceptIds");
            if (jSONArray.length() > 64) {
                throw new IllegalArgumentException("ids");
            }
            String[] strArr2 = new String[jSONArray.length()];
            HashSet hashSet = new HashSet();
            for (int i5 = i2; i5 < jSONArray.length(); i5++) {
                Object obj = jSONArray.get(i5);
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException("id type");
                }
                String str = (String) obj;
                if (str.length() <= 180) {
                    if (i3 != 0) {
                        if (str.startsWith(h[i3] + ":id/")) {
                            if (!str.matches("^[a-zA-Z0-9_.]+:id/[a-zA-Z0-9_]+$")) {
                            }
                        }
                    } else if (oo0.K0(str)) {
                        if (!str.matches("^[a-zA-Z0-9_.]+:id/[a-zA-Z0-9_]+$") && hashSet.add(str)) {
                            strArr2[i5] = str;
                        }
                    }
                }
                throw new IllegalArgumentException("cross-platform id");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("confirmationWords");
            if (jSONObject3.has("confirmationWords") && jSONArrayOptJSONArray == null) {
                throw new IllegalArgumentException("words type");
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 60) {
                throw new IllegalArgumentException("words limit");
            }
            int length = jSONArrayOptJSONArray == null ? 0 : jSONArrayOptJSONArray.length();
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 < length) {
                Object obj2 = jSONArrayOptJSONArray.get(i6);
                if (!(obj2 instanceof String)) {
                    throw new IllegalArgumentException("word type");
                }
                String str2 = (String) obj2;
                String lowerCase = str2.trim().toLowerCase(Locale.ROOT);
                if (!lowerCase.isEmpty()) {
                    JSONObject jSONObject4 = jSONObject2;
                    if (str2.length() <= 80 && !str2.matches("(?s).*[\\x00-\\x1f].*") && !arrayList.contains(lowerCase)) {
                        arrayList.add(lowerCase);
                        i6++;
                        jSONObject2 = jSONObject4;
                    }
                }
                throw new IllegalArgumentException("invalid word");
            }
            JSONObject jSONObject5 = jSONObject2;
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("textRules");
            if (jSONObject3.has("textRules") && jSONObjectOptJSONObject == null) {
                throw new IllegalArgumentException("text rules");
            }
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!Arrays.asList("accept", "plain", "countdown", "generic", "overlay", "confirmed", "noise", "strong", "pickup", "legacy", "ac").contains(next)) {
                        throw new IllegalArgumentException("rule group");
                    }
                    JSONArray jSONArray2 = jSONObjectOptJSONObject.getJSONArray(next);
                    Iterator<String> it = itKeys;
                    if (jSONArray2.length() > 64) {
                        throw new IllegalArgumentException("rule limit");
                    }
                    ak[] akVarArr = new ak[jSONArray2.length()];
                    HashSet hashSet2 = new HashSet();
                    JSONObject jSONObject6 = jSONObjectOptJSONObject;
                    ArrayList arrayList2 = new ArrayList();
                    long j3 = j2;
                    int i7 = 0;
                    while (i7 < jSONArray2.length()) {
                        if (jSONArray2.get(i7) instanceof String) {
                            String strTrim = jSONArray2.getString(i7).trim();
                            HashMap map4 = map;
                            Locale locale = Locale.ROOT;
                            if (hashSet2.add(strTrim.toLowerCase(locale))) {
                                HashSet hashSet3 = hashSet2;
                                akVarArr[i7] = new ak(jSONArray2.getString(i7));
                                String lowerCase2 = jSONArray2.getString(i7).trim().toLowerCase(locale);
                                if (lowerCase2.charAt(0) != '&') {
                                    arrayList2.add(lowerCase2.substring(1));
                                } else {
                                    Collections.addAll(arrayList2, lowerCase2.substring(1).split("\\|", -1)[0].split("/", -1));
                                }
                                i7++;
                                hashSet2 = hashSet3;
                                map = map4;
                            }
                        }
                        throw new IllegalArgumentException("duplicate rule");
                    }
                    map2.put(next, akVarArr);
                    map3.put(next, (String[]) arrayList2.toArray(new String[0]));
                    itKeys = it;
                    jSONObjectOptJSONObject = jSONObject6;
                    j2 = j3;
                    map = map;
                }
            }
            HashMap map5 = map;
            map5.put(strArr[i3], new ua0(jSONObject3.getBoolean("enabled"), strArr2, (String[]) arrayList.toArray(new String[0]), map2, map3));
            i3++;
            map = map5;
            i2 = 0;
            jSONObject2 = jSONObject5;
            j2 = j2;
        }
        return new cb(j2, map);
    }

    public static gn0 d0(ArrayList arrayList, on0 on0Var, on0 on0Var2, h20 h20Var) {
        gn0 gn0Var;
        int i2;
        int i3;
        Iterator it;
        int size;
        StringBuilder sb;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        fn0 fn0Var = null;
        int i4 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            int i5 = on0Var2.d;
            int i6 = on0Var2.b;
            int i7 = on0Var2.c;
            int i8 = on0Var2.a;
            if (!zHasNext) {
                if (i4 == 0 || fn0Var == null) {
                    return null;
                }
                arrayList2.add(new fn0(fn0Var.a, on0Var2.a, on0Var2.b, on0Var2.c, on0Var2.d));
                if (arrayList2.size() <= 513) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList3.sort(Comparator.comparingInt(new fa(8)).thenComparingInt(new fa(9)));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        fn0 fn0Var2 = (fn0) it3.next();
                        int i9 = fn0Var2.d;
                        int i10 = fn0Var2.b;
                        if (i9 > i10 && (i3 = fn0Var2.e) > (i2 = fn0Var2.c)) {
                            String str = fn0Var2.a;
                            if (!h20Var.test(str)) {
                                size = arrayList4.size() - 1;
                                while (true) {
                                    if (size < 0) {
                                        it = it3;
                                        size = -1;
                                        break;
                                    }
                                    fn0 fn0Var3 = (fn0) arrayList4.get(size);
                                    int i11 = fn0Var3.e;
                                    int i12 = fn0Var3.c;
                                    it = it3;
                                    int iMin = Math.min(i11 - i12, i3 - i2);
                                    int iMin2 = Math.min(fn0Var3.e, i3) - Math.max(i12, i2);
                                    int i13 = i10 - fn0Var3.d;
                                    if (!h20Var.test(fn0Var3.a) && iMin2 * 2 >= iMin && i13 >= 0 && i13 <= Math.max(12, iMin * 3)) {
                                        break;
                                    }
                                    size--;
                                    it3 = it;
                                }
                            } else {
                                it = it3;
                                size = -1;
                                break;
                            }
                            if (size < 0) {
                                arrayList4.add(fn0Var2);
                            } else {
                                fn0 fn0Var4 = (fn0) arrayList4.get(size);
                                int i14 = fn0Var4.b;
                                String str2 = fn0Var4.a;
                                if (i14 <= i10) {
                                    sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append(" ");
                                    sb.append(str);
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(str);
                                    sb.append(" ");
                                    sb.append(str2);
                                }
                                arrayList4.set(size, new fn0(sb.toString().replaceAll("(?<=\\d)\\s*\\.\\s*(?=\\d)", ".").replaceAll("(?i)(\\d)\\s+(km|m)\\b", "$1 $2"), Math.min(fn0Var4.b, i10), Math.min(fn0Var4.c, i2), Math.max(fn0Var4.d, fn0Var2.d), Math.max(fn0Var4.e, i3)));
                            }
                            it3 = it;
                        }
                    }
                    arrayList4.sort(Comparator.comparingInt(new fa(6)).thenComparingInt(new fa(7)));
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = arrayList4.iterator();
                    boolean z = false;
                    fn0 fn0Var5 = null;
                    while (true) {
                        if (!it4.hasNext()) {
                            if (fn0Var5 != null && z) {
                                float fA = hn0.a(arrayList5);
                                m80 m80VarB = ln0.b(arrayList5, true, true);
                                if (fA > 0.0f) {
                                    gn0Var = new gn0(fA, m80VarB, fn0Var5);
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        fn0 fn0Var6 = (fn0) it4.next();
                        if (fn0Var6.d > fn0Var6.b && fn0Var6.e > fn0Var6.c) {
                            String str3 = fn0Var6.a;
                            if (h20Var.test(str3)) {
                                if (fn0Var5 == null) {
                                    fn0Var5 = fn0Var6;
                                }
                            } else if (fn0Var5 == null) {
                                arrayList5.add(str3);
                                String lowerCase = str3.toLowerCase(Locale.ROOT);
                                if (lowerCase.matches(".*\\d\\s*(?:km|m)\\b.*") || lowerCase.matches(".*\\b(?:auto|bike|suv|cash payment|card payment|pickup|pick up|drop)\\b.*")) {
                                    z = true;
                                }
                            }
                        }
                        gn0Var = null;
                        break;
                    }
                }
                gn0Var = null;
                if (gn0Var == null) {
                    return null;
                }
                fn0 fn0Var7 = gn0Var.c;
                if (fn0Var7.b == i8 && fn0Var7.c == i6 && fn0Var7.d == i7 && fn0Var7.e == i5) {
                    return gn0Var;
                }
                return null;
            }
            fn0 fn0Var8 = (fn0) it2.next();
            if (on0Var.b(fn0Var8)) {
                if (h20Var.test(fn0Var8.a)) {
                    i4++;
                    int i15 = (fn0Var8.b + fn0Var8.d) / 2;
                    int i16 = (fn0Var8.c + fn0Var8.e) / 2;
                    int i17 = (i8 + i7) / 2;
                    int i18 = (i6 + i5) / 2;
                    int iMax = Math.max(24, on0Var2.c());
                    int i19 = i15 - i17;
                    if (Math.abs(i19) <= iMax) {
                        int i20 = i16 - i18;
                        if (Math.abs(i20) <= iMax) {
                            if (fn0Var != null) {
                                if (Math.abs(i20) + Math.abs(i19) < Math.abs(((fn0Var.c + fn0Var.e) / 2) - i18) + Math.abs(((fn0Var.b + fn0Var.d) / 2) - i17)) {
                                }
                            }
                            fn0Var = fn0Var8;
                        }
                    }
                    return null;
                }
                arrayList2.add(fn0Var8);
            }
        }
    }

    public static final boolean f0(String str) {
        yn0.m(str, "method");
        return (yn0.d(str, "GET") || yn0.d(str, "HEAD")) ? false : true;
    }

    public static String[] g(String str) {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        return ua0Var == null ? f : ua0Var.b;
    }

    public static String[] g0() {
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get("rapido");
        return ua0Var == null ? f : ua0Var.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        if (r3.f(r0) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object h0(int r2, x.jn0 r3) {
        /*
            r0 = 0
            android.view.accessibility.AccessibilityNodeInfo r0 = r3.c()     // Catch: java.lang.RuntimeException -> L5 java.lang.Throwable -> L35
        L5:
            r1 = 33
            if (r2 >= r1) goto La
            return r0
        La:
            if (r0 == 0) goto L13
            boolean r2 = r3.f(r0)     // Catch: java.lang.RuntimeException -> L12
            if (r2 != 0) goto L13
        L12:
            return r0
        L13:
            android.view.accessibility.AccessibilityNodeInfo r2 = r3.h()
            if (r2 == 0) goto L32
            if (r2 != r0) goto L1c
            goto L32
        L1c:
            if (r0 == 0) goto L2c
            boolean r1 = r3.f(r2)     // Catch: java.lang.RuntimeException -> L28
            if (r1 == 0) goto L2c
            r3.a(r2)     // Catch: java.lang.RuntimeException -> L28
            return r0
        L28:
            r3.a(r2)
            return r0
        L2c:
            if (r0 == 0) goto L31
            r3.a(r0)
        L31:
            return r2
        L32:
            if (r0 != 0) goto L35
            r0 = r2
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.va0.h0(int, x.jn0):java.lang.Object");
    }

    public static final int i(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static ArrayList i0(ArrayList arrayList, HashSet hashSet, vc0 vc0Var) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) vc0Var.apply(obj);
            if (str == null || str.isEmpty() || !hashSet.contains(str)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static int j(CharSequence charSequence, CharSequence charSequence2) {
        String strR = oo0.r(charSequence);
        String strR2 = oo0.r(charSequence2);
        if (!zm0.a(strR) || !zm0.a(strR2)) {
            return -1;
        }
        int iN0 = n0("uber", "generic", strR);
        int iN1 = n0("uber", "generic", strR2);
        if (iN0 < 0 && iN1 < 0) {
            return (l0("uber", "accept", strR) || l0("uber", "accept", strR2)) ? 2 : -1;
        }
        if (iN0 < 0) {
            iN0 = iN1;
        } else if (iN1 >= 0) {
            iN0 = Math.min(iN0, iN1);
        }
        return Math.min(iN0, 1);
    }

    public static boolean j0(float f2, float f3, float f4, String str, String str2, float f5, float f6, float f7, String str3, String str4) {
        if (x(f2, f3, f4, str, str2, f5, f6, f7, str3, str4)) {
            return (P(f2) && P(f5)) || (P(f3) && P(f6) && P(f4) && P(f7));
        }
        return false;
    }

    public static on0 k(on0 on0Var, on0 on0Var2, int i2) {
        if (on0Var.a(on0Var2)) {
            return new on0(on0Var.a, Math.max(on0Var.b, on0Var2.b - Math.min(on0Var.c(), Math.max(480, Math.round(i2 > 0 ? i2 * 0.7f : 900.0f)))), on0Var.c, Math.min(on0Var.d, Math.max(8, on0Var2.c() / 3) + on0Var2.d));
        }
        return null;
    }

    public static TextView k0(Activity activity, String str, int i2, int i3) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i2);
        textView.setTextColor(i3);
        textView.setPadding(0, E(activity, 7), 0, E(activity, 7));
        textView.setLineSpacing(E(activity, 3), 1.0f);
        return textView;
    }

    public static boolean l(String str, String str2) {
        if (str == null || str2 == null || str.trim().isEmpty() || str2.trim().isEmpty()) {
            return false;
        }
        String strTrim = str.trim();
        Locale locale = Locale.ROOT;
        String strReplaceAll = strTrim.toLowerCase(locale).replaceAll("\\s+", " ");
        String strReplaceAll2 = str2.trim().toLowerCase(locale).replaceAll("\\s+", " ");
        return (strReplaceAll.equals(strReplaceAll2) || strReplaceAll.contains(strReplaceAll2) || strReplaceAll2.contains(strReplaceAll)) ? false : true;
    }

    public static boolean l0(String str, String str2, CharSequence charSequence) {
        return n0(str, str2, charSequence) >= 0;
    }

    public static boolean m(CharSequence charSequence, boolean z) {
        return oo0.g0(charSequence) || ((charSequence == null || charSequence.length() == 0) && z);
    }

    public static String[] m0(String str, String str2) {
        boolean zEquals = "ola".equals(str);
        String[] strArr = f;
        if (zEquals && "countdown".equals(str2)) {
            return strArr;
        }
        cb cbVar = i;
        ua0 ua0Var = cbVar == null ? null : (ua0) ((Map) cbVar.c).get(str);
        String[] strArr2 = ua0Var != null ? (String[]) ua0Var.h.get(str2) : null;
        return strArr2 == null ? strArr : strArr2;
    }

    public static synchronized void n(SharedPreferences sharedPreferences, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        S(sharedPreferences);
        try {
            cb cbVar = i;
            if (cbVar != null && jSONObject.optLong("revision", -1L) < cbVar.b) {
                return;
            }
            cb cbVarC0 = c0(jSONObject);
            sharedPreferences.edit().putString("verifiedEngineConfigV1", jSONObject.toString()).apply();
            i = cbVarC0;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x002c A[RETURN] */
    public static int n0(String str, String str2, CharSequence charSequence) {
        boolean zIsEmpty;
        CharSequence charSequence2 = charSequence;
        if ("ola".equals(str)) {
            if ("countdown".equals(str2)) {
                return -1;
            }
            if ("plain".equals(str2)) {
                String strC = b20.c(charSequence);
                zIsEmpty = strC.isEmpty();
                charSequence2 = strC;
                if (zIsEmpty) {
                    return -1;
                }
            } else {
                charSequence2 = charSequence;
                if ("accept".equals(str2)) {
                    String strC2 = b20.c(charSequence);
                    zIsEmpty = strC2.isEmpty();
                    charSequence2 = strC2;
                    if (zIsEmpty) {
                        return -1;
                    }
                }
            }
        }
        return U(str, str2, ak.a(charSequence2));
    }

    public static GradientDrawable o(int i2, int i3, int i4, Activity activity) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(E(activity, i4));
        gradientDrawable.setStroke(E(activity, 1), i3);
        return gradientDrawable;
    }

    public static void o0(j9 j9Var, byte[] bArr) {
        long j2;
        yn0.m(j9Var, "cursor");
        yn0.m(bArr, "key");
        int length = bArr.length;
        int i2 = 0;
        do {
            byte[] bArr2 = j9Var.j;
            int i3 = j9Var.k;
            int i4 = j9Var.l;
            if (bArr2 != null) {
                while (i3 < i4) {
                    int i5 = i2 % length;
                    bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                    i3++;
                    i2 = i5 + 1;
                }
            }
            long j3 = j9Var.i;
            k9 k9Var = j9Var.f;
            yn0.j(k9Var);
            if (j3 == k9Var.g) {
                throw new IllegalStateException("no more bytes".toString());
            }
            j2 = j9Var.i;
        } while (j9Var.a(j2 == -1 ? 0L : j2 + ((long) (j9Var.l - j9Var.k))) != -1);
    }

    public static void p(Activity activity, TextView textView, SharedPreferences sharedPreferences, String str) {
        JSONObject jSONObject;
        if (textView == null || !(textView.getParent() instanceof LinearLayout)) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) textView.getParent();
        TextView textView2 = (TextView) linearLayout.findViewWithTag("fc_upgrade_pro");
        if (textView2 == null) {
            textView2 = new TextView(activity);
            textView2.setTag("fc_upgrade_pro");
            textView2.setText("✦  UPGRADE TO PRO  ›");
            textView2.setTextSize(12.0f);
            textView2.setTypeface(Typeface.DEFAULT, 1);
            textView2.setTextColor(-11453676);
            textView2.setPadding(E(activity, 12), E(activity, 10), E(activity, 12), E(activity, 10));
            textView2.setBackground(o(-6233, -2508689, 14, activity));
            linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        }
        try {
            jSONObject = new JSONObject(sharedPreferences.getString("proUpgradeJson", "{}"));
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        textView2.setVisibility(jSONObject.optBoolean("enabled", false) ? 0 : 8);
        textView2.setOnClickListener(new n7(sharedPreferences, activity, str, 3));
    }

    public static int s(CharSequence charSequence, CharSequence charSequence2) {
        int iJ = j(charSequence, charSequence2);
        if (iJ >= 0) {
            return iJ;
        }
        return ((en0.b(charSequence) || en0.b(charSequence2)) && z(charSequence) && z(charSequence2)) ? 4 : -1;
    }

    public static void t(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.G, i2, i3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                w(context, y, "Theme.MaterialComponents");
            }
        }
        w(context, f54x, "Theme.AppCompat");
    }

    public static void u(yd ydVar, st stVar, xd xdVar) {
        xdVar.o = -1;
        xdVar.p = -1;
        int i2 = ydVar.p0[0];
        int[] iArr = xdVar.p0;
        if (i2 != 2 && iArr[0] == 4) {
            hd hdVar = xdVar.I;
            int i3 = hdVar.g;
            int iR = ydVar.r();
            hd hdVar2 = xdVar.K;
            int i4 = iR - hdVar2.g;
            hdVar.i = stVar.k(hdVar);
            hdVar2.i = stVar.k(hdVar2);
            stVar.d(hdVar.i, i3);
            stVar.d(hdVar2.i, i4);
            xdVar.o = 2;
            xdVar.Y = i3;
            int i5 = i4 - i3;
            xdVar.U = i5;
            int i6 = xdVar.b0;
            if (i5 < i6) {
                xdVar.U = i6;
            }
        }
        if (ydVar.p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        hd hdVar3 = xdVar.J;
        int i7 = hdVar3.g;
        int iL = ydVar.l();
        hd hdVar4 = xdVar.L;
        int i8 = iL - hdVar4.g;
        hdVar3.i = stVar.k(hdVar3);
        hdVar4.i = stVar.k(hdVar4);
        stVar.d(hdVar3.i, i7);
        stVar.d(hdVar4.i, i8);
        if (xdVar.a0 > 0 || xdVar.g0 == 8) {
            hd hdVar5 = xdVar.M;
            uh0 uh0VarK = stVar.k(hdVar5);
            hdVar5.i = uh0VarK;
            stVar.d(uh0VarK, xdVar.a0 + i7);
        }
        xdVar.p = 2;
        xdVar.Z = i7;
        int i9 = i8 - i7;
        xdVar.V = i9;
        int i10 = xdVar.c0;
        if (i9 < i10) {
            xdVar.V = i10;
        }
    }

    public static void v(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.G, i2, i3);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            int length = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i4], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i4++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static void w(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
                typedArrayObtainStyledAttributes.recycle();
                throw new IllegalArgumentException(th0.i("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static boolean x(float f2, float f3, float f4, String str, String str2, float f5, float f6, float f7, String str3, String str4) {
        return (C(f2, f5, 0.05f) || C(f3, f6, 0.15f) || C(f4, f7, 0.15f) || l(str, str3) || l(str2, str4)) ? false : true;
    }

    public static boolean y(gn0 gn0Var, gn0 gn0Var2) {
        if (gn0Var != null) {
            if (Math.abs(gn0Var.a - gn0Var2.a) < 0.01f) {
                m80 m80Var = gn0Var.b;
                float f2 = m80Var.a;
                m80 m80Var2 = gn0Var2.b;
                if (f2 >= 0.0f) {
                    float f3 = m80Var2.a;
                    if (f3 < 0.0f || Math.abs(f2 - f3) < 0.001f) {
                    }
                }
                float f4 = m80Var.b;
                if (f4 >= 0.0f) {
                    float f5 = m80Var2.b;
                    if (f5 < 0.0f || Math.abs(f4 - f5) < 0.001f) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean z(CharSequence charSequence) {
        String strReplaceAll = oo0.r(charSequence).trim().replaceAll("\\s+", " ");
        return strReplaceAll.isEmpty() || strReplaceAll.matches("(?i)(?:button(?:[, ]+double tap to activate)?|double tap to activate)[.!]?") || en0.b(strReplaceAll) || j(strReplaceAll, null) >= 0;
    }

    public abstract void J(float f2, float f3, dh0 dh0Var);

    public abstract View Y(int i2);

    public abstract void Z(int i2);

    @Override // x.fq0
    public void a() {
    }

    public abstract void a0(Typeface typeface);

    public abstract boolean b0();

    public abstract Object e0(Intent intent, int i2);

    @Override // x.fq0
    public void f() {
    }

    public void q(int i2) {
        new Handler(Looper.getMainLooper()).post(new jb0(i2, 0, this));
    }

    public void r(Typeface typeface) {
        new Handler(Looper.getMainLooper()).post(new c4(this, 1, typeface));
    }
}
