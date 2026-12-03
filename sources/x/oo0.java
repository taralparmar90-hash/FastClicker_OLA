package x;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.SavedStateHandleAttacher;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class oo0 {
    public static volatile no0 a = null;
    public static volatile boolean b = false;
    public static boolean c = false;
    public static long d = 0;
    public static Network e = null;
    public static boolean f = false;
    public static final n8 g = new n8();
    public static final int[][] h = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] i = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] j = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] k = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    public static final String[][] l = {new String[]{"LESS SETUP. MORE FOCUS.\n\nYour day should revolve around your work—not repeatedly checking a wireless shell connection. Pro gives compatible phones a dedicated USB input device. Once the app, device and required permissions are ready, you can focus on your ride preferences instead of repeating Shizuku setup.\n\nShizuku and Developer Options are not required for the connected dongle-input route. Accessibility, USB authorization, an eligible app plan and the phone’s normal operating requirements still apply. If you use the app without the device, its fallback requirements can differ.", "A COMPLETE START, NOT JUST A BOARD.\n\nThe ₹1,499 kit includes the Pro device, a USB data cable, an OTG adapter and one month of app-plan access. Ask the admin to confirm the connector, supported phone, platform selection and included plan before payment.\n\nKeep the cable and adapter with your kit. The phone must support USB host/OTG, and the device needs a stable physical connection. The admin can explain the activation and first-use steps before you book.", "OWN YOUR DEVICE. KNOW YOUR COSTS.\n\nThis is a device purchase, not monthly device rental. There is no recurring device charge for keeping the device. The included app plan covers one month; continued app access after that requires the applicable plan renewal.\n\nLifetime device ownership does not mean a lifetime app subscription, an unlimited hardware warranty or guaranteed compatibility with every future phone/software update. Confirm available support, delivery charges and any warranty/return terms with the admin before paying.", "BUILT AROUND THE WAY YOU WORK.\n\nA long trip can take you away from familiar Wi-Fi. A physical USB input route reduces your dependence on wireless shell pairing for device input. That is the practical reason to consider Pro—not simply a new badge.\n\nThe developer reports successful ride-acceptance tests and recommends Pro based on that experience. This is a team-tested recommendation, not independent certification or a promise that every ride will be won. Availability, competing drivers, phone performance, permissions and platform behavior still matter.\n\nYour selected filters still decide which rides qualify. Speed should work with your preferences, not replace them. Use your phone safely while parked and follow the platform’s rules.", "A CLEAR BOOKING PROCESS.\n\n1 · Send your name, registered mobile, full delivery address and PIN code.\n2 · Ask the admin to confirm phone compatibility, current stock, final charges and the included plan.\n3 · Complete payment only through the confirmed official channel.\n4 · Get activation, dispatch and tracking details from the admin.\n\nThis launch batch is stated to have 10 units available; stock can change and the admin must confirm your reservation. Estimated delivery is 3–4 days after dispatch, depending on destination and courier.\n\nBook now opens a WhatsApp enquiry—it does not automatically charge you, reserve stock, activate a plan or send your address. Review and send the message yourself. Never share your password or OTP in a booking message."}, new String[]{"बार-बार सेटअप नहीं। अपने काम पर फोकस।\n\nआपका समय rides और अपने काम के लिए है—बार-बार wireless shell connection check करने के लिए नहीं। Compatible फोन पर Pro एक dedicated USB input device देता है। App, device और जरूरी permissions तैयार हों तो हर बार Shizuku setup दोहराने के बजाय अपनी ride preferences पर ध्यान दें।\n\nConnected dongle-input route के लिए Shizuku और Developer Options जरूरी नहीं हैं। Accessibility, USB authorization, eligible app plan और फोन की सामान्य जरूरतें लागू रहेंगी। Device निकाला हो तो fallback की requirements अलग हो सकती हैं।", "सिर्फ डिवाइस नहीं—शुरुआत की पूरी किट।\n\n₹1,499 में Pro device, USB data cable, OTG adapter और 1 महीने का app-plan access शामिल है। Payment से पहले admin से अपने फोन का connector, supported model, platforms और included plan confirm करें।\n\nCable और OTG को kit के साथ रखें। फोन में USB host/OTG support और stable physical connection जरूरी है। पहली बार device कैसे लगाना है, activation और permissions कैसे पूरी करनी हैं—बुकिंग से पहले admin से समझ सकते हैं।", "डिवाइस अपना। खर्च पूरी तरह साफ।\n\nयह device की एक बार खरीद है, monthly rental नहीं। Device रखने का recurring monthly charge नहीं है। साथ मिला app plan 1 महीने का है; उसके बाद app इस्तेमाल करने के लिए applicable plan renewal अलग होगा।\n\nLifetime device ownership का मतलब lifetime app subscription, unlimited hardware warranty या भविष्य के हर phone/software पर guarantee नहीं है। Delivery charges, support और warranty/return terms payment से पहले admin से confirm करें।", "दूर के सफर में कम wireless निर्भरता।\n\nRide लेकर दूर जाने पर आसपास अपना Wi-Fi मिलना आसान नहीं होता। Physical USB input route device-input के लिए wireless shell pairing पर निर्भरता कम करता है। Pro चुनने का यही practical फायदा है—सिर्फ नाम बदलना नहीं, connection का तरीका आसान करना।\n\nDeveloper ने अपनी testing में rides successfully accept होने की जानकारी दी है और उसी अनुभव पर Pro recommend किया है। यह team-tested recommendation है; independent certification या हर ride मिलने की guarantee नहीं। Ride availability, दूसरे drivers, phone performance, permissions और platform behavior का असर रहता है।\n\nआपके selected filters ही तय करेंगे कि कौन-सी ride qualify होती है। Speed आपकी preferences के साथ काम करे, उनकी जगह नहीं। फोन सुरक्षित जगह गाड़ी रोककर इस्तेमाल करें और platform rules follow करें।", "बुकिंग से delivery तक—हर step साफ।\n\n1 · अपना नाम, registered mobile, पूरा delivery address और PIN code भेजें।\n2 · Admin से phone compatibility, current stock, final charges और included plan confirm करें।\n3 · Confirmed official channel से ही payment करें।\n4 · Activation, dispatch और tracking details admin से लें।\n\nइस launch batch में बताई गई उपलब्धता 10 units है। Stock बदल सकता है; reservation admin confirm करेगा। Dispatch के बाद estimated delivery 3–4 दिन है, destination और courier के अनुसार समय बदल सकता है।\n\nBook now सिर्फ WhatsApp enquiry खोलता है—अपने आप payment, stock reservation, plan activation या address send नहीं होता। Message पढ़कर खुद send करें। Booking में password या OTP कभी share न करें।"}, new String[]{"குறைந்த அமைப்பு வேலை. அதிக கவனம்.\n\nஉங்கள் நேரம் வேலைக்காக இருக்க வேண்டும்; wireless shell இணைப்பை மீண்டும் மீண்டும் சரிபார்ப்பதற்காக அல்ல. இணக்கமான phoneக்கு Pro ஒரு தனி USB input device அளிக்கிறது. App, device மற்றும் தேவையான permissions தயாரான பின் Shizuku setupஐ மீண்டும் செய்வதற்குப் பதில் ride preferences மீது கவனம் செலுத்தலாம்.\n\nஇணைந்த dongle-input routeக்கு Shizuku, Developer Options தேவையில்லை. Accessibility, USB authorization மற்றும் தகுதியான active app plan தேவை. Device இல்லாத fallbackக்கு வேறு தேவைகள் இருக்கலாம்.", "தொடங்குவதற்கான முழுமையான தொகுப்பு.\n\n₹1,499 kitல் Pro device, USB data cable, OTG adapter மற்றும் ஒரு மாத app-plan access உள்ளன. Paymentக்கு முன் connector, phone support, platforms மற்றும் included planஐ admin உடன் உறுதிசெய்யவும்.\n\nPhoneல் USB host/OTG support மற்றும் நிலையான cable connection அவசியம். Activation, permissions மற்றும் முதல் பயன்பாட்டு வழிமுறைகளை முன்கூட்டியே கேளுங்கள்.", "சாதனம் உங்களுடையது. செலவு தெளிவாக.\n\nஇது ஒருமுறை device purchase; மாத வாடகை அல்ல. சாதனத்திற்கு recurring monthly charge இல்லை. சேர்க்கப்பட்ட app plan ஒரு மாதம்; அதன்பின் பொருந்தும் app-plan renewal தனியாகும்.\n\nLifetime device ownership என்பது lifetime app subscription, unlimited warranty அல்லது எதிர்கால எல்லா phone/softwareக்கும் guarantee அல்ல. Delivery charges, support, warranty மற்றும் return termsஐ paymentக்கு முன் admin உடன் உறுதிசெய்யவும்.", "பயணத்தில் குறைந்த wireless சார்பு.\n\nநீண்ட ride உங்களை வழக்கமான Wi-Fiயிலிருந்து தூரம் கொண்டு செல்லலாம். USB input route, device inputக்கான wireless shell pairing சார்பைக் குறைக்கிறது. இது Proவின் நடைமுறை பயன்.\n\nDeveloper தனது testingல் rides வெற்றிகரமாக accept ஆனதாக தெரிவித்து அந்த அனுபவத்தின் அடிப்படையில் பரிந்துரைக்கிறார். இது team-tested recommendation; independent certification அல்லது எல்லா rideக்கும் உறுதி அல்ல. Phone, permissions, competing drivers மற்றும் platform behavior முடிவை பாதிக்கலாம்.\n\nஉங்கள் filters தகுதியான ridesஐத் தீர்மானிக்கும். பாதுகாப்பாக நிறுத்திய பின் phoneஐப் பயன்படுத்துங்கள்; platform விதிகளைப் பின்பற்றுங்கள்.", "முன்பதிவின் ஒவ்வொரு படியும் தெளிவு.\n\n1 · பெயர், registered mobile, முழு address, PIN code அனுப்புங்கள்.\n2 · Compatibility, current stock, final charges, included planஐ உறுதிசெய்யுங்கள்.\n3 · உறுதிப்படுத்திய official channelல் மட்டும் payment செய்யுங்கள்.\n4 · Activation, dispatch, tracking விவரங்களை adminஇடம் பெறுங்கள்.\n\nLaunch batchல் தெரிவிக்கப்பட்ட stock 10 units; தற்போதைய இருப்பை admin உறுதிசெய்வார். Dispatchக்கு பின் delivery மதிப்பீடு 3–4 நாட்கள்; இடம், courierப்படி மாறலாம்.\n\nBook now WhatsApp enquiryஐ மட்டும் திறக்கும்; automatic payment, reservation அல்லது plan activation இல்லை. Messageஐ review செய்து நீங்களே அனுப்புங்கள். Password, OTP பகிர வேண்டாம்."}, new String[]{"సెటప్ తక్కువ. పనిపై దృష్టి ఎక్కువ.\n\nమీ సమయం పనికి ఉపయోగపడాలి—wireless shell connectionని పదేపదే చెక్ చేయడానికి కాదు. అనుకూల phoneకి Pro ప్రత్యేక USB input device ఇస్తుంది. App, device, permissions సిద్ధమైన తరువాత Shizuku setup మళ్లీ చేయడం బదులు ride preferencesపై దృష్టి పెట్టండి.\n\nConnected dongle-input routeకి Shizuku, Developer Options అవసరం లేదు. Accessibility, USB authorization, eligible active app plan అవసరం. Device లేకుండా fallback requirements వేరుగా ఉండవచ్చు.", "ప్రారంభానికి పూర్తి కిట్.\n\n₹1,499 kitలో Pro device, USB data cable, OTG adapter, ఒక నెల app-plan access ఉన్నాయి. Payment ముందు connector, phone support, platforms, included planని adminతో నిర్ధారించండి.\n\nPhoneకి USB host/OTG support, స్థిరమైన cable connection అవసరం. Activation, permissions, మొదటి వినియోగం గురించి బుకింగ్ ముందే అడగండి.", "పరికరం మీదే. ఖర్చు స్పష్టంగా.\n\nఇది ఒకసారి device purchase; monthly rental కాదు. Deviceకి recurring monthly charge లేదు. Included app plan ఒక నెల; తరువాత applicable app-plan renewal వేరు.\n\nLifetime device ownership అంటే lifetime app subscription, unlimited warranty లేదా భవిష్యత్తులో ప్రతి phone/softwareకి guarantee కాదు. Delivery charges, support, warranty, return termsని payment ముందు adminతో నిర్ధారించండి.", "ప్రయాణంలో wireless ఆధారం తగ్గించండి.\n\nదూరపు ride తరువాత పరిచయమైన Wi-Fi దొరకకపోవచ్చు. USB input route వల్ల device-input కోసం wireless shell pairingపై ఆధారం తగ్గుతుంది. ఇదే Pro యొక్క practical ప్రయోజనం.\n\nDeveloper తన testingలో rides విజయవంతంగా accept అయినట్లు తెలిపి ఆ అనుభవంతో Proని recommend చేస్తున్నారు. ఇది team-tested recommendation; independent certification లేదా ప్రతి rideకి హామీ కాదు. Phone, permissions, ఇతర drivers, platform behavior ఫలితాన్ని ప్రభావితం చేస్తాయి.\n\nమీ filters qualify అయ్యే ridesని నిర్ణయిస్తాయి. వాహనం సురక్షితంగా ఆపిన తరువాత phone వాడండి; platform నియమాలు పాటించండి.", "బుకింగ్ నుంచి delivery వరకు స్పష్టమైన దశలు.\n\n1 · పేరు, registered mobile, పూర్తి address, PIN code పంపండి.\n2 · Compatibility, current stock, final charges, included plan నిర్ధారించండి.\n3 · Confirm చేసిన official channelలోనే payment చేయండి.\n4 · Activation, dispatch, tracking details admin నుంచి పొందండి.\n\nLaunch batchలో తెలిపిన stock 10 units; ప్రస్తుత stockని admin నిర్ధారిస్తారు. Dispatch తరువాత అంచనా delivery 3–4 రోజులు; ప్రాంతం, courier బట్టి మారవచ్చు.\n\nBook now కేవలం WhatsApp enquiry తెరుస్తుంది; automatic payment, reservation, plan activation కాదు. Message review చేసి మీరే పంపండి. Password, OTP share చేయవద్దు."}, new String[]{"सेटअप कमी. कामावर अधिक लक्ष.\n\nतुमचा वेळ कामासाठी आहे—पुन्हा पुन्हा wireless shell connection तपासण्यासाठी नाही. Compatible फोनसाठी Pro dedicated USB input device देतो. App, device आणि permissions तयार झाल्यावर Shizuku setup पुन्हा करण्याऐवजी ride preferencesवर लक्ष द्या.\n\nConnected dongle-input routeसाठी Shizuku आणि Developer Options लागत नाहीत. Accessibility, USB authorization आणि eligible active app plan आवश्यक. Device काढल्यावर fallbackच्या requirements वेगळ्या असू शकतात.", "सुरुवातीसाठी पूर्ण किट.\n\n₹1,499 kitमध्ये Pro device, USB data cable, OTG adapter आणि एक महिन्याचा app-plan access आहे. Paymentपूर्वी connector, phone support, platforms आणि included plan adminकडून confirm करा.\n\nफोनला USB host/OTG support व stable cable connection आवश्यक. Activation, permissions आणि प्रथम वापराच्या stepsबद्दल बुकिंगपूर्वी विचारा.", "डिव्हाइस तुमचे. खर्च स्पष्ट.\n\nही एकदाच device purchase आहे, monthly rental नाही. Deviceचा recurring monthly charge नाही. Included app plan एक महिन्याचा; पुढील applicable app-plan renewal वेगळा.\n\nLifetime device ownership म्हणजे lifetime app subscription, unlimited warranty किंवा भविष्यातील प्रत्येक phone/softwareवर guarantee नाही. Delivery charges, support, warranty व return terms paymentपूर्वी adminकडून confirm करा.", "प्रवासात wirelessवर कमी अवलंबित्व.\n\nलांब rideनंतर ओळखीचे Wi-Fi उपलब्ध असेलच असे नाही. USB input routeमुळे device-inputसाठी wireless shell pairingवर अवलंबित्व कमी होते. Proचा हा प्रत्यक्ष उपयोग आहे.\n\nDeveloperने स्वतःच्या testingमध्ये rides successfully accept झाल्याचे सांगितले असून त्या अनुभवावर Pro recommend केला आहे. ही team-tested recommendation; independent certification किंवा प्रत्येक ride मिळण्याची guarantee नाही. Phone, permissions, इतर drivers आणि platform behaviorचा परिणाम होतो.\n\nतुमचे filtersच योग्य rides ठरवतात. वाहन सुरक्षित थांबवून फोन वापरा आणि platform नियम पाळा.", "बुकिंगपासून deliveryपर्यंत स्पष्ट प्रक्रिया.\n\n1 · नाव, registered mobile, पूर्ण address आणि PIN code पाठवा.\n2 · Compatibility, current stock, final charges व included plan confirm करा.\n3 · Confirmed official channelनेच payment करा.\n4 · Activation, dispatch व tracking details adminकडून घ्या.\n\nLaunch batchचा सांगितलेला stock 10 units आहे; सध्याचा stock admin confirm करेल. Dispatchनंतर deliveryचा अंदाज 3–4 दिवस; ठिकाण व courierनुसार बदलू शकतो.\n\nBook now फक्त WhatsApp enquiry उघडतो; automatic payment, reservation किंवा plan activation होत नाही. Message वाचून स्वतः send करा. Password किंवा OTP share करू नका."}};
    public static final ek m = new ek();
    public static final ek n = new ek();
    public static final ek o = new ek();
    public static volatile boolean p = false;
    public static volatile String q = null;
    public static volatile String r = null;
    public static boolean s = true;
    public static Field t;
    public static boolean u;

    public static final void A(xf0 xf0Var) {
        tf0 tf0Var;
        String str;
        yn0.m(xf0Var, "<this>");
        ct ctVar = xf0Var.h().q;
        if (ctVar != ct.g && ctVar != ct.h) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        uf0 uf0VarB = xf0Var.b();
        uf0VarB.getClass();
        Iterator it = uf0VarB.a.iterator();
        do {
            kf0 kf0Var = (kf0) it;
            if (!kf0Var.hasNext()) {
                tf0Var = null;
                break;
            }
            Map.Entry entry = (Map.Entry) kf0Var.next();
            yn0.l(entry, "components");
            str = (String) entry.getKey();
            tf0Var = (tf0) entry.getValue();
        } while (!yn0.d(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        if (tf0Var == null) {
            pf0 pf0Var = new pf0(xf0Var.b(), (xp0) xf0Var);
            xf0Var.b().b("androidx.lifecycle.internal.SavedStateHandlesProvider", pf0Var);
            xf0Var.h().b(new SavedStateHandleAttacher(pf0Var));
        }
    }

    public static Typeface A0(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, vt.h(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static boolean B(int i2, int i3, CharSequence charSequence) {
        return i2 >= 0 && i2 == i3 && (va0.N(charSequence) || b0(charSequence));
    }

    public static String[] B0(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String[][] strArr3 = {strArr, strArr2};
        for (int i2 = 0; i2 < 2; i2++) {
            String[] strArr4 = strArr3[i2];
            if (strArr4 != null) {
                for (String str : strArr4) {
                    String strTrim = r(str).trim();
                    if (!strTrim.isEmpty() && zm0.a(strTrim)) {
                        linkedHashSet.add(strTrim);
                    }
                }
            }
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public static String C(String str, String str2) {
        String strM1 = m1(str, str2);
        if (str == null || str.trim().isEmpty() || str2 == null) {
            return strM1;
        }
        String strTrim = str.trim();
        Locale locale = Locale.ROOT;
        String strReplaceAll = strTrim.toLowerCase(locale).replaceAll("\\s+", " ");
        String strReplaceAll2 = str2.trim().toLowerCase(locale).replaceAll("\\s+", " ");
        return (strReplaceAll2.length() <= strReplaceAll.length() || !strReplaceAll2.contains(strReplaceAll)) ? strM1 : str2;
    }

    public static String C0(String str) {
        return ("distance".equals(str) || "fare_distance".equals(str)) ? str : "fare";
    }

    public static String D(String str) {
        if ("ola".equals(str)) {
            return "ola";
        }
        if ("porter".equals(str)) {
            return "porter";
        }
        if ("uber".equals(str)) {
            return "uber";
        }
        return "combo".equals(str) ? "combo" : "rapido";
    }

    public static String D0(String str) {
        return ("fare".equals(str) || "fare_distance".equals(str)) ? str : "distance";
    }

    public static void E(Object obj, y00 y00Var, int i2, BooleanSupplier booleanSupplier, Predicate predicate, Predicate predicate2) {
        if (obj == null) {
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(new x00(obj));
        int i3 = 0;
        while (!arrayDeque.isEmpty()) {
            try {
                if (booleanSupplier.getAsBoolean()) {
                    while (arrayDeque.size() > 1) {
                        y00Var.a(((x00) arrayDeque.pop()).a);
                    }
                    return;
                }
                x00 x00Var = (x00) arrayDeque.peek();
                int i4 = x00Var.b;
                Object obj2 = x00Var.a;
                if (i4 < 0) {
                    if (!predicate.test(obj2)) {
                        x00Var.b = 0;
                    } else {
                        if (predicate2.test(obj2)) {
                            while (arrayDeque.size() > 1) {
                                y00Var.a(((x00) arrayDeque.pop()).a);
                            }
                            return;
                        }
                        x00Var.b = y00Var.p(obj2);
                    }
                }
                int i5 = x00Var.c;
                if (i5 >= x00Var.b) {
                    arrayDeque.pop();
                    if (!arrayDeque.isEmpty()) {
                        y00Var.a(obj2);
                    }
                } else if (i3 >= i2) {
                    while (arrayDeque.size() > 1) {
                        y00Var.a(((x00) arrayDeque.pop()).a);
                    }
                    return;
                } else {
                    i3++;
                    x00Var.c = i5 + 1;
                    AccessibilityNodeInfo accessibilityNodeInfoN = y00Var.n(i5, obj2);
                    if (accessibilityNodeInfoN != null) {
                        arrayDeque.push(new x00(accessibilityNodeInfoN));
                    }
                }
            } catch (Throwable th) {
                while (arrayDeque.size() > 1) {
                    y00Var.a(((x00) arrayDeque.pop()).a);
                }
                throw th;
            }
        }
        while (arrayDeque.size() > 1) {
            y00Var.a(((x00) arrayDeque.pop()).a);
        }
    }

    public static String E0(String str, String str2) {
        return (str == null || !str.matches("\\d{1,2}:\\d{2}")) ? str2 : str;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[Catch: all -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:26:0x0060, B:30:0x0067, B:34:0x0070, B:46:0x0094, B:51:0x00a1, B:57:0x00ad, B:72:0x00e1, B:73:0x00e4, B:49:0x009b, B:55:0x00a7, B:65:0x00ca, B:70:0x00d4), top: B:95:0x0060, outer: #2, inners: #3 }] */
    public static boolean F(Object obj, y00 y00Var, int i2, BooleanSupplier booleanSupplier, Predicate predicate, Predicate predicate2) {
        boolean z = false;
        if (obj == null || booleanSupplier.getAsBoolean() || !predicate.test(obj)) {
            return false;
        }
        if (predicate2.test(obj)) {
            return true;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new x00(obj));
        int i3 = 0;
        boolean z2 = true;
        while (!arrayDeque.isEmpty() && i3 < i2) {
            try {
                if (booleanSupplier.getAsBoolean()) {
                    if (z2) {
                        arrayDeque.removeFirst();
                    }
                    while (!arrayDeque.isEmpty()) {
                        y00Var.a(((x00) arrayDeque.removeFirst()).a);
                    }
                    return false;
                }
                x00 x00Var = (x00) arrayDeque.removeFirst();
                boolean z3 = !z2;
                try {
                    int iP = x00Var.b;
                    Object obj2 = x00Var.a;
                    if (iP < 0) {
                        iP = y00Var.p(obj2);
                    }
                    for (int i4 = 0; i4 < iP && i3 < i2; i4++) {
                        if (booleanSupplier.getAsBoolean()) {
                            if (z3) {
                                y00Var.a(obj2);
                            }
                            while (!arrayDeque.isEmpty()) {
                                y00Var.a(((x00) arrayDeque.removeFirst()).a);
                            }
                            return false;
                        }
                        i3++;
                        AccessibilityNodeInfo accessibilityNodeInfoN = y00Var.n(i4, obj2);
                        if (accessibilityNodeInfoN != null) {
                            try {
                                if (!predicate.test(accessibilityNodeInfoN)) {
                                    y00Var.a(accessibilityNodeInfoN);
                                } else {
                                    if (predicate2.test(accessibilityNodeInfoN)) {
                                        y00Var.a(accessibilityNodeInfoN);
                                        if (z3) {
                                            y00Var.a(obj2);
                                        }
                                        while (!arrayDeque.isEmpty()) {
                                            y00Var.a(((x00) arrayDeque.removeFirst()).a);
                                        }
                                        return true;
                                    }
                                    int iP2 = i3 < i2 ? y00Var.p(accessibilityNodeInfoN) : 0;
                                    if (iP2 > 0) {
                                        x00 x00Var2 = new x00(accessibilityNodeInfoN);
                                        x00Var2.b = iP2;
                                        arrayDeque.addLast(x00Var2);
                                    } else {
                                        y00Var.a(accessibilityNodeInfoN);
                                    }
                                }
                            } catch (Throwable th) {
                                y00Var.a(accessibilityNodeInfoN);
                                throw th;
                            }
                        }
                    }
                    if (z3) {
                        try {
                            y00Var.a(obj2);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    z2 = false;
                } catch (Throwable th3) {
                    if (z3) {
                        y00Var.a(x00Var.a);
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                z = z2;
            }
            if (z) {
                arrayDeque.removeFirst();
            }
            while (!arrayDeque.isEmpty()) {
                y00Var.a(((x00) arrayDeque.removeFirst()).a);
            }
            throw th;
        }
        if (z2) {
            arrayDeque.removeFirst();
        }
        while (!arrayDeque.isEmpty()) {
            y00Var.a(((x00) arrayDeque.removeFirst()).a);
        }
        return false;
    }

    public static float F0(float f2, float f3) {
        if (Float.isFinite(f2) && f2 >= 0.0f) {
            return f2;
        }
        if (!Float.isFinite(f3) || f3 < 0.0f) {
            return -1.0f;
        }
        return f3;
    }

    public static Object G(Object obj, ym0 ym0Var, int i2, int i3, BooleanSupplier booleanSupplier) throws Throwable {
        AccessibilityNodeInfo accessibilityNodeInfoG;
        if (obj != null && i2 >= 1 && i3 >= 0 && !booleanSupplier.getAsBoolean()) {
            try {
                int iD = ym0Var.d(obj);
                if (iD >= 0) {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    int i4 = 0;
                    try {
                        AccessibilityNodeInfo accessibilityNodeInfoG2 = ym0Var.g(obj);
                        if (accessibilityNodeInfoG2 == null) {
                            if (i2 <= 0) {
                                arrayDeque.isEmpty();
                            }
                            while (!arrayDeque.isEmpty()) {
                                Y0(ym0Var, ((xm0) arrayDeque.pop()).a);
                            }
                        } else {
                            arrayDeque.push(new xm0(0, accessibilityNodeInfoG2));
                            int i5 = 0;
                            while (!arrayDeque.isEmpty() && i5 < i2) {
                                try {
                                    if (booleanSupplier.getAsBoolean()) {
                                        if (i5 >= i2) {
                                            arrayDeque.isEmpty();
                                        }
                                        while (!arrayDeque.isEmpty()) {
                                            Y0(ym0Var, ((xm0) arrayDeque.pop()).a);
                                        }
                                    } else {
                                        xm0 xm0Var = (xm0) arrayDeque.pop();
                                        Object obj2 = xm0Var.a;
                                        i5++;
                                        try {
                                            try {
                                                if (ym0Var.d(obj2) != iD) {
                                                    continue;
                                                } else {
                                                    try {
                                                        int iB = ym0Var.b(obj2);
                                                        if (iB >= 0 && iB < Integer.MAX_VALUE && (accessibilityNodeInfoG = ym0Var.g(obj2)) != null) {
                                                            Y0(ym0Var, obj2);
                                                            if (i5 >= i2) {
                                                                arrayDeque.isEmpty();
                                                            }
                                                            while (!arrayDeque.isEmpty()) {
                                                                Y0(ym0Var, ((xm0) arrayDeque.pop()).a);
                                                            }
                                                            try {
                                                                ym0Var.i();
                                                            } catch (RuntimeException unused) {
                                                            }
                                                            return accessibilityNodeInfoG;
                                                        }
                                                    } catch (RuntimeException e2) {
                                                        ym0Var.e(e2);
                                                    }
                                                    int i6 = xm0Var.b;
                                                    if (i6 < i3 && arrayDeque.size() < i2) {
                                                        List listJ = ym0Var.j(i2 - arrayDeque.size(), obj2);
                                                        int iMin = listJ == null ? 0 : Math.min(listJ.size(), i2 - arrayDeque.size());
                                                        if (listJ != null) {
                                                            for (int size = listJ.size() - 1; size >= 0; size--) {
                                                                Object obj3 = listJ.get(size);
                                                                if (obj3 != null) {
                                                                    if (size < iMin) {
                                                                        arrayDeque.push(new xm0(i6 + 1, obj3));
                                                                    } else {
                                                                        Y0(ym0Var, obj3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (RuntimeException e3) {
                                                ym0Var.e(e3);
                                            }
                                            Y0(ym0Var, obj2);
                                        } catch (Throwable th) {
                                            Y0(ym0Var, obj2);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i4 = i5;
                                    if (i4 >= i2) {
                                        arrayDeque.isEmpty();
                                    }
                                    while (!arrayDeque.isEmpty()) {
                                        Y0(ym0Var, ((xm0) arrayDeque.pop()).a);
                                    }
                                    try {
                                        ym0Var.i();
                                    } catch (RuntimeException unused2) {
                                    }
                                    throw th;
                                }
                            }
                            if (i5 >= i2) {
                                arrayDeque.isEmpty();
                            }
                            while (!arrayDeque.isEmpty()) {
                                Y0(ym0Var, ((xm0) arrayDeque.pop()).a);
                            }
                        }
                        ym0Var.i();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (RuntimeException unused3) {
            }
        }
        return null;
    }

    public static synchronized void G0(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            if (f) {
                return;
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                if (connectivityManager == null) {
                    return;
                }
                Network activeNetwork = connectivityManager.getActiveNetwork();
                e = activeNetwork;
                b = activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
                connectivityManager.registerDefaultNetworkCallback(new mo0());
                f = true;
            } catch (RuntimeException unused) {
                b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int H(float[] fArr, int[] iArr, byte[] bArr) {
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < 6; i3++) {
            int iCeil = (int) Math.ceil(fArr[i3]);
            iArr[i3] = iCeil;
            if (i2 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i2 = iCeil;
            }
            if (i2 == iCeil) {
                bArr[i3] = (byte) (bArr[i3] + 1);
            }
        }
        return i2;
    }

    public static String[] I(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                linkedHashSet.add(str);
            }
        }
        for (String str2 : strArr2) {
            if (str2 != null && !str2.isEmpty()) {
                linkedHashSet.add(str2);
            }
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public static String J(String str) {
        if (str != null) {
            for (String str2 : str.split(",")) {
                String strTrim = str2.trim();
                if ("rapido".equals(strTrim) || "ola".equals(strTrim) || "porter".equals(strTrim) || "uber".equals(strTrim)) {
                    return strTrim;
                }
            }
        }
        return "rapido";
    }

    public static int J0(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            return 0;
        }
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                return Math.max(0, jSONObject.optInt(str, 0));
            }
        }
        return 0;
    }

    public static boolean K(int i2, long j2, long j3) {
        long j4 = j3 - j2;
        return i2 == 0 && j4 >= 0 && j4 <= 150;
    }

    public static boolean K0(String str) {
        int iIndexOf;
        return str != null && (iIndexOf = str.indexOf(":id/")) > 0 && g0(str.substring(0, iIndexOf));
    }

    public static String L(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("fc_prefs", 0);
        String string = sharedPreferences.getString("secureSessionToken", "");
        if (string == null || string.isEmpty()) {
            String string2 = sharedPreferences.getString("sessionToken", "");
            if (string2 != null && !string2.trim().isEmpty()) {
                String strTrim = string2.trim();
                S0(context, strTrim);
                String string3 = sharedPreferences.getString("secureSessionToken", "");
                if (string3 != null && !string3.isEmpty()) {
                    sharedPreferences.edit().remove("sessionToken").apply();
                    return strTrim;
                }
            }
            return "";
        }
        String str = q;
        String str2 = r;
        if (string.equals(str) && str2 != null) {
            return str2;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Base64.decode(string, 2));
            int i2 = byteBufferWrap.getInt();
            if (i2 >= 12 && i2 <= 32 && byteBufferWrap.remaining() > i2) {
                byte[] bArr = new byte[i2];
                byteBufferWrap.get(bArr);
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr2);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, R(), new GCMParameterSpec(128, bArr));
                String str3 = new String(cipher.doFinal(bArr2), StandardCharsets.UTF_8);
                q = string;
                r = str3;
                return str3;
            }
            return "";
        } catch (Exception unused) {
            s(context);
            return "";
        }
    }

    public static void L0(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, int i2) {
        if (i2 == 3 || M0(accessibilityNodeInfo, i2) || accessibilityService == null || accessibilityNodeInfo == null) {
            return;
        }
        try {
            Rect rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            if (rect.width() > 0 && rect.height() > 0) {
                float fExactCenterX = rect.exactCenterX();
                float fHeight = (rect.height() * 0.3f) + rect.top;
                float fHeight2 = (rect.height() * 0.72f) + rect.top;
                Path path = new Path();
                if (i2 == 1) {
                    path.moveTo(fExactCenterX, fHeight2);
                    path.lineTo(fExactCenterX, fHeight);
                } else {
                    path.moveTo(fExactCenterX, fHeight);
                    path.lineTo(fExactCenterX, fHeight2);
                }
                accessibilityService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 320L)).build(), null, null);
            }
        } catch (Throwable unused) {
        }
    }

    public static int M(Context context, int i2, int i3) {
        Integer numValueOf;
        TypedValue typedValueZ0 = Z0(context, i2);
        if (typedValueZ0 != null) {
            int i4 = typedValueZ0.resourceId;
            numValueOf = Integer.valueOf(i4 != 0 ? context.getColor(i4) : typedValueZ0.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i3;
    }

    public static boolean M0(AccessibilityNodeInfo accessibilityNodeInfo, int i2) {
        if (i2 == 3) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = null;
        if (accessibilityNodeInfo != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(accessibilityNodeInfo);
            Rect rect = new Rect();
            long j2 = -1;
            int i3 = 0;
            while (!arrayDeque.isEmpty()) {
                int i4 = i3 + 1;
                if (i3 >= 300) {
                    break;
                }
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayDeque.poll();
                if (accessibilityNodeInfo3.isScrollable() && accessibilityNodeInfo3.isVisibleToUser()) {
                    accessibilityNodeInfo3.getBoundsInScreen(rect);
                    long jMax = ((long) Math.max(0, rect.width())) * ((long) Math.max(0, rect.height()));
                    if (jMax > j2) {
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        j2 = jMax;
                    }
                }
                for (int i5 = 0; i5 < accessibilityNodeInfo3.getChildCount(); i5++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo3.getChild(i5);
                    if (child != null) {
                        arrayDeque.add(child);
                    }
                }
                i3 = i4;
            }
        }
        if (accessibilityNodeInfo2 == null) {
            return false;
        }
        return accessibilityNodeInfo2.performAction(i2 == 1 ? 4096 : 8192);
    }

    public static int N(View view, int i2) {
        Context context = view.getContext();
        TypedValue typedValueB1 = b1(i2, view.getContext(), view.getClass().getCanonicalName());
        int i3 = typedValueB1.resourceId;
        return i3 != 0 ? context.getColor(i3) : typedValueB1.data;
    }

    public static String N0(JSONArray jSONArray) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strOptString = jSONArray.optString(i2, "");
                if ("day".equals(strOptString) || "weekly".equals(strOptString) || "15days".equals(strOptString)) {
                    linkedHashSet.add(strOptString);
                }
            }
        }
        linkedHashSet.add("monthly");
        return TextUtils.join(",", linkedHashSet);
    }

    public static ColorStateList O(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !z.u(drawable)) {
            return null;
        }
        return z.d(drawable).getColorStateList();
    }

    public static String O0(JSONArray jSONArray) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String lowerCase = jSONArray.optString(i2, "").trim().toLowerCase(Locale.ROOT);
                if ("rapido".equals(lowerCase) || "ola".equals(lowerCase) || "porter".equals(lowerCase) || "uber".equals(lowerCase)) {
                    linkedHashSet.add(lowerCase);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public static final Class P(qs qsVar) {
        yn0.m(qsVar, "<this>");
        Class clsA = ((kb) qsVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static boolean P0(String str, String str2) {
        if (str2 == null || str2.trim().isEmpty()) {
            return false;
        }
        if (str == null || str.trim().isEmpty()) {
            return "rapido".equals(str2) || "ola".equals(str2) || "porter".equals(str2) || "uber".equals(str2);
        }
        for (String str3 : str.split(",")) {
            if (str2.equals(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public static int Q(List list) {
        yn0.m(list, "<this>");
        return list.size() - 1;
    }

    public static void Q0(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static SecretKey R() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("fc_session_key_v1", null);
        if (entry instanceof KeyStore.SecretKeyEntry) {
            return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("fc_session_key_v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
        return keyGenerator.generateKey();
    }

    public static int[] R0(int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i2 < 0 || i3 < 0 || i6 < 160 || i7 < 36 || i6 < i7 * 2) {
            return null;
        }
        int i8 = i7 / 2;
        int i9 = i3 + i8;
        return new int[]{i2 + Math.max(48, Math.min(i6 / 4, i8 + 18)), i9, i4 - Math.max(18, Math.min(i6 / 12, i7 / 3)), i9};
    }

    public static final int S(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 >= i3) {
                return i3;
            }
            int i5 = i3 % i4;
            if (i5 < 0) {
                i5 += i4;
            }
            int i6 = i2 % i4;
            if (i6 < 0) {
                i6 += i4;
            }
            int i7 = (i5 - i6) % i4;
            if (i7 < 0) {
                i7 += i4;
            }
            return i3 - i7;
        }
        if (i4 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i2 <= i3) {
            return i3;
        }
        int i8 = -i4;
        int i9 = i2 % i8;
        if (i9 < 0) {
            i9 += i8;
        }
        int i10 = i3 % i8;
        if (i10 < 0) {
            i10 += i8;
        }
        int i11 = (i9 - i10) % i8;
        if (i11 < 0) {
            i11 += i8;
        }
        return i3 + i11;
    }

    public static void S0(Context context, String str) {
        if (str == null || str.isEmpty()) {
            s(context);
            return;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, R());
            byte[] bArrDoFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
            byte[] iv = cipher.getIV();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iv.length + 4 + bArrDoFinal.length);
            byteBufferAllocate.putInt(iv.length).put(iv).put(bArrDoFinal);
            String strEncodeToString = Base64.encodeToString(byteBufferAllocate.array(), 2);
            context.getSharedPreferences("fc_prefs", 0).edit().putString("secureSessionToken", strEncodeToString).apply();
            q = strEncodeToString;
            r = str;
        } catch (Exception unused) {
            q = null;
            r = null;
            context.getSharedPreferences("fc_prefs", 0).edit().remove("secureSessionToken").apply();
        }
    }

    public static boolean U(JSONObject jSONObject) {
        if (jSONObject.has("error") || !(jSONObject.opt("planActive") instanceof Boolean)) {
            return false;
        }
        Object objOpt = jSONObject.opt("expiryMs");
        if (!(objOpt instanceof Number)) {
            return false;
        }
        double dDoubleValue = ((Number) objOpt).doubleValue();
        return Double.isFinite(dDoubleValue) && dDoubleValue >= 0.0d;
    }

    public static void V(int i2, xd xdVar, md mdVar, boolean z) {
        hd hdVar;
        hd hdVar2;
        hd hdVar3;
        hd hdVar4;
        if (xdVar.m) {
            return;
        }
        if (!(xdVar instanceof yd) && xdVar.A() && l(xdVar)) {
            yd.W(xdVar, mdVar, new n8());
        }
        hd hdVarJ = xdVar.j(2);
        hd hdVarJ2 = xdVar.j(4);
        int iD = hdVarJ.d();
        int iD2 = hdVarJ2.d();
        HashSet<hd> hashSet = hdVarJ.a;
        char c2 = 0;
        if (hashSet != null && hdVarJ.c) {
            for (hd hdVar5 : hashSet) {
                xd xdVar2 = hdVar5.d;
                int i3 = i2 + 1;
                boolean zL = l(xdVar2);
                if (xdVar2.A() && zL) {
                    yd.W(xdVar2, mdVar, new n8());
                }
                hd hdVar6 = xdVar2.I;
                hd hdVar7 = xdVar2.K;
                char c3 = ((hdVar5 == hdVar6 && (hdVar4 = hdVar7.f) != null && hdVar4.c) || (hdVar5 == hdVar7 && (hdVar3 = hdVar6.f) != null && hdVar3.c)) ? (char) 1 : c2;
                int i4 = xdVar2.p0[c2];
                if (i4 != 3 || zL) {
                    if (!xdVar2.A()) {
                        if (hdVar5 == hdVar6 && hdVar7.f == null) {
                            int iE = hdVar6.e() + iD;
                            xdVar2.K(iE, xdVar2.r() + iE);
                        } else if (hdVar5 == hdVar7 && hdVar6.f == null) {
                            int iE2 = iD - hdVar7.e();
                            xdVar2.K(iE2 - xdVar2.r(), iE2);
                        } else if (c3 != 0 && !xdVar2.y()) {
                            i1(i3, xdVar2, mdVar, z);
                        }
                        V(i3, xdVar2, mdVar, z);
                    }
                } else if (i4 == 3 && xdVar2.v >= 0 && xdVar2.u >= 0 && ((xdVar2.g0 == 8 || (xdVar2.r == 0 && xdVar2.W == 0.0f)) && !xdVar2.y() && !xdVar2.F && c3 != 0 && !xdVar2.y())) {
                    j1(i3, xdVar, mdVar, xdVar2, z);
                }
                c2 = 0;
            }
        }
        if (xdVar instanceof rp) {
            return;
        }
        HashSet<hd> hashSet2 = hdVarJ2.a;
        if (hashSet2 != null && hdVarJ2.c) {
            for (hd hdVar8 : hashSet2) {
                xd xdVar3 = hdVar8.d;
                int i5 = i2 + 1;
                boolean zL2 = l(xdVar3);
                if (xdVar3.A() && zL2) {
                    yd.W(xdVar3, mdVar, new n8());
                }
                hd hdVar9 = xdVar3.I;
                hd hdVar10 = xdVar3.K;
                boolean z2 = (hdVar8 == hdVar9 && (hdVar2 = hdVar10.f) != null && hdVar2.c) || (hdVar8 == hdVar10 && (hdVar = hdVar9.f) != null && hdVar.c);
                int i6 = xdVar3.p0[0];
                if (i6 != 3 || zL2) {
                    if (!xdVar3.A()) {
                        if (hdVar8 == hdVar9 && hdVar10.f == null) {
                            int iE3 = hdVar9.e() + iD2;
                            xdVar3.K(iE3, xdVar3.r() + iE3);
                        } else if (hdVar8 == hdVar10 && hdVar9.f == null) {
                            int iE4 = iD2 - hdVar10.e();
                            xdVar3.K(iE4 - xdVar3.r(), iE4);
                        } else if (z2 && !xdVar3.y()) {
                            i1(i5, xdVar3, mdVar, z);
                        }
                        V(i5, xdVar3, mdVar, z);
                    }
                } else if (i6 == 3 && xdVar3.v >= 0 && xdVar3.u >= 0) {
                    if (xdVar3.g0 != 8) {
                        if (xdVar3.r == 0) {
                            if (xdVar3.W == 0.0f) {
                            }
                        }
                    }
                    if (!xdVar3.y() && !xdVar3.F && z2 && !xdVar3.y()) {
                        j1(i5, xdVar, mdVar, xdVar3, z);
                    }
                }
            }
        }
        xdVar.m = true;
    }

    public static int V0(int i2) {
        if (i2 == 9) {
            return 6;
        }
        if (i2 == 8) {
            return 5;
        }
        return Math.min(4, q(i2));
    }

    public static String W(CharSequence charSequence, String str) {
        int iIndexOf;
        if (str == null || !g0(charSequence) || (iIndexOf = str.indexOf(":id/")) < 0 || !g0(str.substring(0, iIndexOf))) {
            return str;
        }
        return charSequence.toString() + str.substring(iIndexOf);
    }

    public static CharSequence W0(Supplier supplier) {
        try {
            return (CharSequence) supplier.get();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static boolean X(String str, String str2) {
        return (str == null || str2 == null || str.trim().isEmpty() || !str.trim().equalsIgnoreCase(str2.trim())) ? false : true;
    }

    public static void X0(Object obj, ge0 ge0Var, Set set, Set set2) {
        if (set.contains(obj) || !set2.add(obj)) {
            return;
        }
        try {
            ge0Var.a(obj);
        } catch (RuntimeException unused) {
        }
    }

    public static void Y(char c2) {
        String hexString = Integer.toHexString(c2);
        throw new IllegalArgumentException("Illegal character: " + c2 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static void Y0(ym0 ym0Var, Object obj) {
        try {
            ym0Var.a(obj);
        } catch (RuntimeException unused) {
        }
    }

    public static int[] Z(int i2, int i3) {
        int i4 = 0;
        if (i2 <= 0) {
            return new int[0];
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i3 >= 0 && i3 < i2) {
            linkedHashSet.add(Integer.valueOf(i3));
        }
        linkedHashSet.add(0);
        linkedHashSet.add(Integer.valueOf(i2 - 1));
        for (int i5 = 0; i5 < i2; i5++) {
            linkedHashSet.add(Integer.valueOf(i5));
        }
        int[] iArr = new int[linkedHashSet.size()];
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            iArr[i4] = ((Integer) it.next()).intValue();
            i4++;
        }
        return iArr;
    }

    public static TypedValue Z0(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static void a(Context context, Thread thread, Throwable th) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i2 = 0;
        while (i2 < stackTrace.length && i2 < 10) {
            sb.append(i2 == 0 ? "" : " < ");
            sb.append(stackTrace[i2].getClassName().replace("com.fastclicker.", ""));
            sb.append('.');
            sb.append(stackTrace[i2].getMethodName());
            sb.append(':');
            sb.append(stackTrace[i2].getLineNumber());
            i2++;
        }
        Throwable cause = th.getCause();
        StringBuilder sb2 = new StringBuilder("CRASH on thread ");
        sb2.append(thread.getName());
        sb2.append(" ");
        sb2.append(jElapsedRealtime);
        sb2.append(" ms after the process started: ");
        sb2.append(th);
        sb2.append(cause != null ? " | cause: " + cause : "");
        sb2.append(" | at ");
        sb2.append((Object) sb);
        wt.a(context, sb2.toString());
        if (jElapsedRealtime > 30000) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = context.getSharedPreferences("fc_crash_guard", 0);
        StringBuilder sb3 = new StringBuilder();
        for (String str : sharedPreferences.getString("quick", "").split(",")) {
            try {
                long j2 = Long.parseLong(str.trim());
                if (jCurrentTimeMillis - j2 < 600000) {
                    sb3.append(j2);
                    sb3.append(',');
                }
            } catch (Throwable unused) {
            }
        }
        sb3.append(jCurrentTimeMillis);
        sharedPreferences.edit().putString("quick", sb3.toString()).commit();
    }

    public static boolean a0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0 || g0(charSequence) || "android".contentEquals(charSequence) || "com.android.systemui".contentEquals(charSequence);
    }

    public static boolean a1(Context context, int i2, boolean z) {
        TypedValue typedValueZ0 = Z0(context, i2);
        if (typedValueZ0 == null || typedValueZ0.type != 18) {
            return z;
        }
        return typedValueZ0.data != 0;
    }

    public static void b(LinkedHashSet linkedHashSet, CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        String lowerCase = charSequence.toString().trim().toLowerCase(Locale.ROOT);
        if (lowerCase.isEmpty() || lowerCase.length() >= 120) {
            return;
        }
        linkedHashSet.add(lowerCase);
    }

    public static boolean b0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0 || "android".contentEquals(charSequence) || "com.android.systemui".contentEquals(charSequence);
    }

    public static TypedValue b1(int i2, Context context, String str) {
        TypedValue typedValueZ0 = Z0(context, i2);
        if (typedValueZ0 != null) {
            return typedValueZ0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i2)));
    }

    public static boolean c(String str, String str2, String str3) {
        return !str3.isEmpty() && (str == null || str.isEmpty() || str.equals(str3)) && (str2 == null || str2.isEmpty() || str2.equals(str3));
    }

    public static void c0(Context context) {
        if (p) {
            return;
        }
        p = true;
        try {
            Thread.setDefaultUncaughtExceptionHandler(new te(context.getApplicationContext(), Thread.getDefaultUncaughtExceptionHandler()));
        } catch (Throwable unused) {
            p = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    public static synchronized boolean c1(Context context, SharedPreferences sharedPreferences) {
        long jMin;
        if (!c && RideAutoAcceptService.t2(context, sharedPreferences) && sharedPreferences.getBoolean("appOnline", false) && sharedPreferences.getBoolean("autoAcceptAllowed", false)) {
            String string = sharedPreferences.getString("userId", "");
            String string2 = sharedPreferences.getString("planId", "");
            G0(context);
            no0 no0Var = a;
            if (no0Var != null && no0Var.a.equals(string) && no0Var.b.equals(string2)) {
                return d(string, string2);
            }
            long j2 = sharedPreferences.getLong("planVerifiedAt", 0L);
            long j3 = sharedPreferences.getLong("planExpiry", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis <= 0 || j2 <= 0 || j2 > jCurrentTimeMillis || j3 <= jCurrentTimeMillis) {
                jMin = 0;
            } else {
                long j4 = jCurrentTimeMillis - j2;
                if (j4 >= 1800000) {
                    jMin = 0;
                } else {
                    jMin = Math.min(1800000 - j4, j3 - jCurrentTimeMillis);
                }
            }
            if (jMin <= 0) {
                return false;
            }
            a = new no0(string, string2, SystemClock.elapsedRealtime() + jMin);
            return d(string, string2);
        }
        return false;
    }

    public static boolean d(String str, String str2) {
        no0 no0Var = a;
        return b && no0Var != null && no0Var.c > SystemClock.elapsedRealtime() && no0Var.a.equals(str) && no0Var.b.equals(str2);
    }

    public static boolean d0(int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        return i2 > 0 && i3 > 0 && i3 <= 240 && i2 >= Math.round(((float) i3) * 2.2f) && z && z2 && (z3 || z4);
    }

    public static synchronized void d1() {
        a = null;
        c = true;
        d++;
    }

    public static boolean e(boolean z, boolean z2, String str, String str2, String str3, String str4, long j2, long j3, boolean z3, String str5, int i2) {
        if (!z || !z2 || g(str) || g(str3) || str.trim().toLowerCase().startsWith("test-") || str3.trim().toLowerCase().startsWith("test-") || g(str2) || "unknown-device".equals(str2.trim())) {
            return false;
        }
        if (("rapido".equals(str4) || "ola".equals(str4) || "porter".equals(str4) || "uber".equals(str4) || "combo".equals(str4)) && j2 > j3) {
            return (z3 && "rides".equals(str5) && i2 <= 0) ? false : true;
        }
        return false;
    }

    public static boolean e0(int i2) {
        boolean z;
        if (i2 != 0) {
            ThreadLocal threadLocal = hc.a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int iRed = Color.red(i2);
            int iGreen = Color.green(i2);
            int iBlue = Color.blue(i2);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d2 = ((double) iRed) / 255.0d;
            double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = ((double) iGreen) / 255.0d;
            double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            double d4 = ((double) iBlue) / 255.0d;
            double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            z = false;
            dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
            double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
            dArr[1] = d5;
            dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
            if (d5 / 100.0d > 0.5d) {
                return true;
            }
        } else {
            z = false;
        }
        return z;
    }

    public static boolean e1(Context context) {
        try {
            String string = context.getApplicationContext().getSharedPreferences("fc_crash_guard", 0).getString("quick", "");
            if (string.isEmpty()) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            int i2 = 0;
            for (String str : string.split(",")) {
                try {
                    long j3 = Long.parseLong(str.trim());
                    if (jCurrentTimeMillis - j3 < 1800000) {
                        i2++;
                        if (j3 > j2) {
                            j2 = j3;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            return i2 >= 2 && jCurrentTimeMillis - j2 < 1800000;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static int f(zi ziVar, boolean z) {
        int i2 = z ? ziVar.c : ziVar.b;
        int i3 = z ? ziVar.b : ziVar.c;
        byte[][] bArr = (byte[][]) ziVar.d;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte b2 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                byte b3 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b3 == b2) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b2 = b3;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static boolean f0(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static String f1(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!"ola".equals(str) && !"rapido".equals(str) && !"porter".equals(str) && !"uber".equals(str)) {
            return "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            jSONObject2 = jSONObjectOptJSONObject;
        }
        if (jSONObject2 == null) {
            return "";
        }
        return str + "|" + Math.round(((float) jSONObject2.optDouble("minFare", 0.0d)) * 100.0f) + "|" + Math.round(((float) jSONObject2.optDouble("maxPickupKm", 0.0d)) * 100.0f) + "|" + Math.round(((float) jSONObject2.optDouble("minDropKm", 0.0d)) * 100.0f) + "|" + D0(jSONObject2.optString("filterMode", "distance")) + "|" + jSONObject2.optString("dropKeywords", "").trim() + "|" + jSONObject2.optBoolean("includeBonus", true) + "|" + jSONObject2.optBoolean("scheduleEnabled", false) + "|" + E0(jSONObject2.optString("scheduleStart", "06:00"), "06:00") + "|" + E0(jSONObject2.optString("scheduleEnd", "23:00"), "23:00") + "|" + jSONObject2.optBoolean("rejectModeEnabled", false);
    }

    public static boolean g(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean g0(CharSequence charSequence) {
        return charSequence != null && ("com.rapido.rider".contentEquals(charSequence) || "com.rapido.captain".contentEquals(charSequence));
    }

    public static void h(SharedPreferences sharedPreferences) {
        synchronized (oo0.class) {
            d1();
            sharedPreferences.edit().putBoolean("autoAccept", false).putBoolean("appOnline", false).putBoolean("autoAcceptAllowed", false).apply();
        }
    }

    public static boolean h0(int i2, CharSequence charSequence) {
        if (g0(charSequence)) {
            return i2 == 16 || i2 == 32 || i2 == 2048 || i2 == 4096 || i2 == 4194304;
        }
        return false;
    }

    public static boolean i(CharSequence charSequence, boolean z) {
        return va0.N(charSequence) || (z && b0(charSequence));
    }

    public static boolean i0(int i2) {
        return i2 == -1;
    }

    public static void i1(int i2, xd xdVar, md mdVar, boolean z) {
        float f2 = xdVar.d0;
        hd hdVar = xdVar.I;
        int iD = hdVar.f.d();
        hd hdVar2 = xdVar.K;
        int iD2 = hdVar2.f.d();
        int iE = hdVar.e() + iD;
        int iE2 = iD2 - hdVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iR = xdVar.r();
        int i3 = (iD2 - iD) - iR;
        if (iD > iD2) {
            i3 = (iD - iD2) - iR;
        }
        int i4 = ((int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3)) + iD;
        int i5 = i4 + iR;
        if (iD > iD2) {
            i5 = i4 - iR;
        }
        xdVar.K(i4, i5);
        V(i2 + 1, xdVar, mdVar, z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void j(s8 s8Var, dk dkVar, po0 po0Var, int i2, zi ziVar) throws ys0 {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        Object obj = ziVar.d;
        int i9 = 0;
        for (byte[] bArr : (byte[][]) obj) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = h[0].length;
        y(0, 0, ziVar);
        y(ziVar.b - length, 0, ziVar);
        y(0, ziVar.b - length, ziVar);
        x(0, 7, ziVar);
        x(ziVar.b - 8, 7, ziVar);
        x(0, ziVar.b - 8, ziVar);
        z(7, 0, ziVar);
        z(ziVar.c - 8, 0, ziVar);
        z(7, ziVar.c - 7, ziVar);
        if (ziVar.a(8, ziVar.c - 8) == 0) {
            throw new ys0();
        }
        ziVar.b(8, ziVar.c - 8, 1);
        int i10 = po0Var.a;
        int i11 = 5;
        if (i10 >= 2) {
            int[] iArr = j[i10 - 1];
            int length2 = iArr.length;
            int i12 = 0;
            while (i12 < length2) {
                int i13 = iArr[i12];
                if (i13 >= 0) {
                    int length3 = iArr.length;
                    int i14 = i9;
                    while (i14 < length3) {
                        int i15 = iArr[i14];
                        if (i15 >= 0 && i0(ziVar.a(i15, i13))) {
                            int i16 = i15 - 2;
                            int i17 = i13 - 2;
                            int i18 = i9;
                            while (i18 < i11) {
                                int[] iArr2 = i[i18];
                                while (i9 < i11) {
                                    ziVar.b(i16 + i9, i17 + i18, iArr2[i9]);
                                    i9++;
                                    i16 = i16;
                                    i11 = 5;
                                }
                                i18++;
                                i9 = 0;
                                i11 = 5;
                            }
                        }
                        i14++;
                        i9 = 0;
                        i11 = 5;
                    }
                }
                i12++;
                i9 = 0;
                i11 = 5;
            }
        }
        int i19 = 8;
        while (i19 < ziVar.b - 8) {
            int i20 = i19 + 1;
            int i21 = i20 % 2;
            if (i0(ziVar.a(i19, 6))) {
                ziVar.b(i19, 6, i21);
            }
            if (i0(ziVar.a(6, i19))) {
                ziVar.b(6, i19, i21);
            }
            i19 = i20;
        }
        s8 s8Var2 = new s8();
        if (i2 < 0 || i2 >= 8) {
            throw new ys0("Invalid mask pattern");
        }
        int i22 = (dkVar.f << 3) | i2;
        s8Var2.b(i22, 5);
        s8Var2.b(k(i22, 1335), 10);
        s8 s8Var3 = new s8();
        s8Var3.b(21522, 15);
        if (s8Var2.g != s8Var3.g) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i23 = 0;
        while (true) {
            int[] iArr3 = s8Var2.f;
            if (i23 >= iArr3.length) {
                break;
            }
            iArr3[i23] = iArr3[i23] ^ s8Var3.f[i23];
            i23++;
        }
        if (s8Var2.g != 15) {
            throw new ys0("should not happen but we got: " + s8Var2.g);
        }
        int i24 = 0;
        while (true) {
            int i25 = s8Var2.g;
            if (i24 >= i25) {
                break;
            }
            boolean zD = s8Var2.d((i25 - 1) - i24);
            int[] iArr4 = k[i24];
            int i26 = iArr4[0];
            byte[] bArr2 = ((byte[][]) obj)[iArr4[1]];
            byte b2 = zD ? (byte) 1 : (byte) 0;
            bArr2[i26] = b2;
            if (i24 < 8) {
                i8 = (ziVar.b - i24) - 1;
                i7 = 8;
            } else {
                i7 = (ziVar.c - 7) + (i24 - 8);
                i8 = 8;
            }
            ((byte[][]) obj)[i7][i8] = b2;
            i24++;
        }
        if (i10 >= 7) {
            s8 s8Var4 = new s8();
            s8Var4.b(i10, 6);
            s8Var4.b(k(i10, 7973), 12);
            if (s8Var4.g != 18) {
                throw new ys0("should not happen but we got: " + s8Var4.g);
            }
            int i27 = 17;
            for (int i28 = 0; i28 < 6; i28++) {
                for (int i29 = 0; i29 < 3; i29++) {
                    boolean zD2 = s8Var4.d(i27);
                    i27--;
                    int i30 = ziVar.c;
                    byte[] bArr3 = ((byte[][]) obj)[(i30 - 11) + i29];
                    byte b3 = zD2 ? (byte) 1 : (byte) 0;
                    bArr3[i28] = b3;
                    ((byte[][]) obj)[i28][(i30 - 11) + i29] = b3;
                }
            }
        }
        int i31 = ziVar.b - 1;
        int i32 = ziVar.c - 1;
        int i33 = 0;
        int i34 = -1;
        while (i31 > 0) {
            if (i31 == 6) {
                i31--;
            }
            while (i32 >= 0 && i32 < ziVar.c) {
                for (int i35 = 0; i35 < 2; i35++) {
                    int i36 = i31 - i35;
                    if (i0(ziVar.a(i36, i32))) {
                        if (i33 < s8Var.g) {
                            boolean zD3 = s8Var.d(i33);
                            i33++;
                            i3 = zD3;
                        } else {
                            i3 = 0;
                        }
                        if (i2 != -1) {
                            switch (i2) {
                                case 0:
                                    i4 = (i32 + i36) & 1;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case 1:
                                    i4 = i32 & 1;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case 2:
                                    i4 = i36 % 3;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case LinkWire.F_EXIT /* 3 */:
                                    i4 = (i32 + i36) % 3;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case LinkWire.F_ERROR /* 4 */:
                                    i4 = ((i36 / 3) + (i32 / 2)) & 1;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case LinkWire.F_STDIN_CLOSE /* 5 */:
                                    int i37 = i32 * i36;
                                    i4 = (i37 % 3) + (i37 & 1);
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case LinkWire.F_DESTROY /* 6 */:
                                    z = true;
                                    int i38 = i32 * i36;
                                    i5 = i38 & 1;
                                    i6 = i38 % 3;
                                    i4 = (i6 + i5) & 1;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                case 7:
                                    i6 = (i32 * i36) % 3;
                                    z = true;
                                    i5 = (i32 + i36) & 1;
                                    i4 = (i6 + i5) & 1;
                                    if (i4 == 0) {
                                        i3 = ~i3;
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException(th0.f("Invalid mask pattern: ", i2));
                            }
                        }
                        ((byte[][]) obj)[i32][i36] = (byte) i3;
                    }
                }
                i32 += i34;
            }
            i34 = -i34;
            i32 += i34;
            i31 -= 2;
        }
        if (i33 == s8Var.g) {
            return;
        }
        throw new ys0("Not all bits consumed: " + i33 + '/' + s8Var.g);
    }

    public static boolean j0(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        if ("Accept".contentEquals(charSequence)) {
            return true;
        }
        String strA = ak.a(charSequence);
        return "accept".equals(strA) || va0.U("rapido", "accept", strA) >= 0;
    }

    public static void j1(int i2, xd xdVar, md mdVar, xd xdVar2, boolean z) {
        float f2 = xdVar2.d0;
        hd hdVar = xdVar2.I;
        int iE = hdVar.e() + hdVar.f.d();
        hd hdVar2 = xdVar2.K;
        int iD = hdVar2.f.d() - hdVar2.e();
        if (iD >= iE) {
            int iR = xdVar2.r();
            if (xdVar2.g0 != 8) {
                int i3 = xdVar2.r;
                if (i3 == 2) {
                    if (!(xdVar instanceof yd)) {
                        xdVar = xdVar.T;
                    }
                    iR = (int) (xdVar2.d0 * 0.5f * xdVar.r());
                } else if (i3 == 0) {
                    iR = iD - iE;
                }
                iR = Math.max(xdVar2.u, iR);
                int i4 = xdVar2.v;
                if (i4 > 0) {
                    iR = Math.min(i4, iR);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iR)) + 0.5f));
            xdVar2.K(i5, iR + i5);
            V(i2 + 1, xdVar2, mdVar, z);
        }
    }

    public static int k(int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
        int i4 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i2 << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i4) {
            iNumberOfLeadingZeros2 ^= i3 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i4);
        }
        return iNumberOfLeadingZeros2;
    }

    public static boolean k0(JSONObject jSONObject) {
        return jSONObject.optBoolean("revoked", false) || jSONObject.optBoolean("forceLock", false) || jSONObject.optBoolean("forcePlanLock", false) || jSONObject.optBoolean("banned", false) || jSONObject.optBoolean("blocked", false) || jSONObject.optBoolean("deviceBlocked", false) || jSONObject.optBoolean("adminBlocked", false);
    }

    public static void k1(int i2, xd xdVar, md mdVar) {
        float f2 = xdVar.e0;
        hd hdVar = xdVar.J;
        int iD = hdVar.f.d();
        hd hdVar2 = xdVar.L;
        int iD2 = hdVar2.f.d();
        int iE = hdVar.e() + iD;
        int iE2 = iD2 - hdVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iL = xdVar.l();
        int i3 = (iD2 - iD) - iL;
        if (iD > iD2) {
            i3 = (iD - iD2) - iL;
        }
        int i4 = (int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3);
        int i5 = iD + i4;
        int i6 = i5 + iL;
        if (iD > iD2) {
            i5 = iD - i4;
            i6 = i5 - iL;
        }
        xdVar.L(i5, i6);
        s1(i2 + 1, xdVar, mdVar);
    }

    public static boolean l(xd xdVar) {
        int[] iArr = xdVar.p0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        xd xdVar2 = xdVar.T;
        yd ydVar = xdVar2 != null ? (yd) xdVar2 : null;
        if (ydVar != null) {
            int i4 = ydVar.p0[0];
        }
        if (ydVar != null) {
            int i5 = ydVar.p0[1];
        }
        boolean z = i2 == 1 || xdVar.B() || i2 == 2 || (i2 == 3 && xdVar.r == 0 && xdVar.W == 0.0f && xdVar.u(0)) || (i2 == 3 && xdVar.r == 1 && xdVar.v(0, xdVar.r()));
        boolean z2 = i3 == 1 || xdVar.C() || i3 == 2 || (i3 == 3 && xdVar.s == 0 && xdVar.W == 0.0f && xdVar.u(1)) || (i3 == 3 && xdVar.s == 1 && xdVar.v(1, xdVar.l()));
        if (xdVar.W <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static boolean l0(char c2) {
        return c2 >= 128 && c2 <= 255;
    }

    public static void l1(int i2, xd xdVar, md mdVar, xd xdVar2) {
        float f2 = xdVar2.e0;
        hd hdVar = xdVar2.J;
        int iE = hdVar.e() + hdVar.f.d();
        hd hdVar2 = xdVar2.L;
        int iD = hdVar2.f.d() - hdVar2.e();
        if (iD >= iE) {
            int iL = xdVar2.l();
            if (xdVar2.g0 != 8) {
                int i3 = xdVar2.s;
                if (i3 == 2) {
                    if (!(xdVar instanceof yd)) {
                        xdVar = xdVar.T;
                    }
                    iL = (int) (f2 * 0.5f * xdVar.l());
                } else if (i3 == 0) {
                    iL = iD - iE;
                }
                iL = Math.max(xdVar2.f59x, iL);
                int i4 = xdVar2.y;
                if (i4 > 0) {
                    iL = Math.min(i4, iL);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iL)) + 0.5f));
            xdVar2.L(i5, iL + i5);
            s1(i2 + 1, xdVar2, mdVar);
        }
    }

    public static boolean m(int i2, int i3, int i4) {
        return i2 >= 0 && (i3 == 16 || (i3 == 2048 && (i4 == 0 || (i4 & 7) != 0)));
    }

    public static boolean m0(char c2) {
        return c2 == ' ' || (c2 >= '0' && c2 <= '9') || (c2 >= 'A' && c2 <= 'Z');
    }

    public static String m1(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            return str2 == null ? "" : str2;
        }
        return str;
    }

    public static boolean n0(char c2) {
        return c2 >= ' ' && c2 <= '^';
    }

    public static boolean n1(float f2, float f3) {
        return Float.isFinite(f2) && Float.isFinite(f3) && f2 >= 0.0f && f3 >= 0.0f && (f3 == 0.0f || f3 >= f2);
    }

    public static boolean o0(char c2) {
        return c2 == ' ' || (c2 >= '0' && c2 <= '9') || (c2 >= 'a' && c2 <= 'z');
    }

    public static boolean o1(long j2, long j3, long j4, long j5, long j6, boolean z) {
        return z && j5 == j6 && j2 > j4 && j3 > 0 && j3 <= j4 && j4 - j3 <= 1800000;
    }

    public static boolean p0(char c2) {
        return c2 == '\r' || c2 == '*' || c2 == '>' || c2 == ' ' || (c2 >= '0' && c2 <= '9') || (c2 >= 'A' && c2 <= 'Z');
    }

    public static synchronized void p1(ContextWrapper contextWrapper, String str, String str2, boolean z, long j2) {
        G0(contextWrapper);
        if (z && str != null && !str.isEmpty() && str2 != null && !str2.isEmpty()) {
            long jMin = Math.min(1800000L, j2 - System.currentTimeMillis());
            if (jMin > 0) {
                a = new no0(str, str2, SystemClock.elapsedRealtime() + jMin);
                c = false;
                return;
            }
        }
        d1();
    }

    public static int q(int i2) {
        if (i2 == 5 || i2 == 6 || i2 == 7) {
            return 1;
        }
        if (i2 == 8 || i2 == 9) {
            return i2;
        }
        if (i2 < 0 || i2 > 4) {
            return 2;
        }
        return i2;
    }

    public static boolean q0(String str) {
        if (va0.l0("ola", "pickup", str) || va0.B(str, "ola") || va0.l0("ola", "strong", str)) {
            return true;
        }
        if (va0.l0("ola", "countdown", str) || va0.l0("ola", "overlay", str) || va0.l0("ola", "accept", str)) {
            return false;
        }
        return va0.l0("ola", "confirmed", str);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0361  */
    /* JADX WARN: Code duplicated, block: B:150:0x036e A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0378  */
    /* JADX WARN: Code duplicated, block: B:153:0x037d A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0387  */
    /* JADX WARN: Code duplicated, block: B:156:0x038c A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x039b A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:163:0x03b2 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:166:0x03cd A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:169:0x03dc A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e7 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f4 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:178:0x0405 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0410  */
    /* JADX WARN: Code duplicated, block: B:181:0x0411  */
    /* JADX WARN: Code duplicated, block: B:182:0x0413  */
    /* JADX WARN: Code duplicated, block: B:185:0x0418 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0423  */
    /* JADX WARN: Code duplicated, block: B:188:0x0425  */
    /* JADX WARN: Code duplicated, block: B:191:0x042a A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0435  */
    /* JADX WARN: Code duplicated, block: B:194:0x043b A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0446  */
    /* JADX WARN: Code duplicated, block: B:198:0x04dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:205:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:206:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:207:0x04f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:213:0x0515 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0550 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0593 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x059a A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x05a2 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x05bc A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x05cd A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x05da A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:241:0x05f7 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x05fd A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0604 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x067d A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:255:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:257:0x06b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x06bc A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:94:0x025d, B:96:0x0265, B:98:0x026f, B:100:0x02bb, B:102:0x02c3, B:104:0x02cb, B:106:0x02d3, B:112:0x02e1, B:120:0x02f4, B:122:0x02fa, B:125:0x0308, B:127:0x0312, B:129:0x0322, B:133:0x032b, B:148:0x0362, B:150:0x036e, B:153:0x037d, B:156:0x038c, B:159:0x039b, B:161:0x03a4, B:163:0x03b2, B:166:0x03cd, B:169:0x03dc, B:172:0x03e7, B:175:0x03f4, B:178:0x0405, B:185:0x0418, B:191:0x042a, B:194:0x043b, B:196:0x044a, B:199:0x04de, B:211:0x04ff, B:213:0x0515, B:214:0x0534, B:216:0x0550, B:218:0x055e, B:219:0x0567, B:227:0x05a2, B:229:0x05bc, B:231:0x05c2, B:232:0x05c7, B:234:0x05cd, B:235:0x05d4, B:237:0x05da, B:240:0x05f3, B:241:0x05f7, B:243:0x05fd, B:245:0x0640, B:247:0x067d, B:249:0x0683, B:251:0x0689, B:252:0x069e, B:261:0x070e, B:298:0x0769, B:292:0x0760, B:259:0x06bc, B:244:0x0604, B:225:0x059a, B:300:0x076b, B:302:0x07ab, B:305:0x07ed, B:304:0x07b3, B:307:0x07f3, B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:317:0x0130, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x070f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0711 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x071f A[Catch: all -> 0x0722, DONT_GENERATE, TryCatch #0 {all -> 0x0722, blocks: (B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:314:0x0717, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0738 A[Catch: all -> 0x0722, TryCatch #0 {all -> 0x0722, blocks: (B:266:0x0717, B:268:0x071a, B:271:0x071f, B:278:0x0726, B:279:0x0727, B:280:0x0728, B:282:0x0738, B:290:0x0753, B:291:0x075f, B:294:0x0765, B:267:0x0718), top: B:314:0x0717, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:286:0x0747 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x0750  */
    /* JADX WARN: Code duplicated, block: B:315:0x0718 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Boolean q1(ContextWrapper contextWrapper, SharedPreferences sharedPreferences, boolean z) {
        long j2;
        String str;
        String str2;
        boolean z2;
        long j3;
        boolean z3;
        int i2;
        boolean z4;
        JSONObject jSONObjectOptJSONObject;
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        double d2;
        float fOptDouble4;
        float fOptDouble5;
        float fOptDouble6;
        String strOptString;
        String strOptString2;
        String str3;
        boolean z5;
        boolean z6;
        boolean z7;
        String strOptString3;
        String strOptString4;
        JSONObject jSONObjectOptJSONObject4;
        String str4;
        float f2;
        int i3;
        float f3;
        int iJ0;
        int iJ1;
        int iJ2;
        int iJ3;
        SharedPreferences.Editor editorEdit;
        String str5;
        boolean z8;
        String strO0;
        int i4;
        long j4;
        boolean z9;
        boolean z10;
        boolean z11;
        long j5;
        String string;
        String str6;
        String strD;
        va0.S(sharedPreferences);
        String string2 = sharedPreferences.getString("userId", "");
        synchronized (oo0.class) {
            j2 = d;
        }
        if (string2.isEmpty()) {
            return Boolean.FALSE;
        }
        try {
            boolean z12 = System.currentTimeMillis() - sharedPreferences.getLong("serviceHeartbeatAt", 0L) < 30000;
            StringBuilder sb = new StringBuilder("https://api.fastclicker.online/api/fc/plans/verify?userId=");
            sb.append(URLEncoder.encode(string2, "UTF-8"));
            sb.append("&deviceId=");
            sb.append(URLEncoder.encode(sharedPreferences.getString("deviceId", ""), "UTF-8"));
            sb.append("&autoAcceptOn=");
            sb.append(sharedPreferences.getBoolean("autoAccept", false));
            sb.append("&accessibilityOn=");
            sb.append(z12);
            sb.append("&category=");
            sb.append(URLEncoder.encode(vt.P(sharedPreferences.getString("category", "rapido"), sharedPreferences.getString("planCategory", ""), sharedPreferences.getString("planPlatforms", "")), "UTF-8"));
            sb.append("&deviceName=");
            sb.append(URLEncoder.encode(o6.l(), "UTF-8"));
            sb.append("&deviceManufacturer=");
            String str7 = Build.MANUFACTURER;
            if (str7 == null) {
                str7 = "";
            }
            sb.append(URLEncoder.encode(str7, "UTF-8"));
            sb.append("&deviceModel=");
            String str8 = Build.MODEL;
            if (str8 == null) {
                str8 = "";
            }
            sb.append(URLEncoder.encode(str8, "UTF-8"));
            sb.append("&androidVersion=");
            sb.append(URLEncoder.encode(String.valueOf(Build.VERSION.RELEASE), "UTF-8"));
            sb.append("&appVersionCode=116");
            HttpURLConnection httpURLConnectionA = bg0.a(contextWrapper, new URL(sb.toString()));
            httpURLConnectionA.setRequestMethod("GET");
            httpURLConnectionA.setUseCaches(false);
            String strL = L(contextWrapper);
            if (!strL.isEmpty()) {
                httpURLConnectionA.setRequestProperty("x-session-token", strL);
            }
            httpURLConnectionA.setConnectTimeout(8000);
            httpURLConnectionA.setReadTimeout(8000);
            int responseCode = httpURLConnectionA.getResponseCode();
            try {
                if (string2.equals(sharedPreferences.getString("userId", "")) && strL.equals(L(contextWrapper))) {
                    if (responseCode != 401 && responseCode != 403 && (responseCode != 404 || !r0(httpURLConnectionA))) {
                        if (responseCode != 200) {
                            httpURLConnectionA.disconnect();
                            return null;
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getInputStream(), StandardCharsets.UTF_8));
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        }
                        httpURLConnectionA.disconnect();
                        JSONObject jSONObject = new JSONObject(sb2.toString());
                        if (!string2.equals(sharedPreferences.getString("userId", "")) || !strL.equals(L(contextWrapper))) {
                            return null;
                        }
                        o6.c(sharedPreferences, jSONObject.optJSONObject("appUpdate"));
                        if (k0(jSONObject)) {
                            h(sharedPreferences);
                            return Boolean.FALSE;
                        }
                        if (!U(jSONObject)) {
                            return null;
                        }
                        va0.n(sharedPreferences, jSONObject.optJSONObject("engineConfig"));
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        if (string2.equals(sharedPreferences.getString("userId", ""))) {
                            boolean z13 = !k0(jSONObject) && jSONObject.optBoolean("fastModeAllowed", false);
                            editorEdit2.putString("fastModeAllowedAccount", z13 ? string2 : "");
                            if (!z13) {
                                editorEdit2.putBoolean("fastModeEnabled", false);
                            }
                        }
                        if (jSONObject.has("rideLogSync")) {
                            editorEdit2.putBoolean("rideLogSyncEnabled", jSONObject.optBoolean("rideLogSync", true));
                        }
                        if (jSONObject.has("strict")) {
                            editorEdit2.putBoolean("serverStrictControl", jSONObject.optBoolean("strict", true));
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("ads");
                        if (jSONObjectOptJSONObject5 != null) {
                            editorEdit2.putString("serverAdsJson", jSONObjectOptJSONObject5.toString());
                        }
                        editorEdit2.apply();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean zOptBoolean = jSONObject.optBoolean("planActive", false);
                        long jOptLong = jSONObject.optLong("expiryMs", 0L);
                        boolean zOptBoolean2 = zOptBoolean && jOptLong > jCurrentTimeMillis;
                        boolean zHas = jSONObject.has("appOnline");
                        boolean zOptBoolean3 = zHas ? jSONObject.optBoolean("appOnline", zOptBoolean2) : zOptBoolean2;
                        if (jSONObject.has("autoAcceptAllowed")) {
                            zOptBoolean2 = jSONObject.optBoolean("autoAcceptAllowed", zOptBoolean2);
                        }
                        String strOptString5 = jSONObject.optString("planId", "");
                        String strOptString6 = jSONObject.optString("planType", "");
                        String strOptString7 = jSONObject.optString("planCategory", "");
                        boolean zOptBoolean4 = jSONObject.optBoolean("isTrial", false);
                        String strOptString8 = jSONObject.optString("trialMode", "");
                        int iOptInt2 = jSONObject.optInt("rideLimit", 0);
                        int iOptInt3 = jSONObject.optInt("remainingRides", 0);
                        boolean zOptBoolean5 = jSONObject.optBoolean("rejectModeAllowed", false);
                        boolean z14 = "rapido".equals(strOptString7) || "ola".equals(strOptString7) || "porter".equals(strOptString7) || "uber".equals(strOptString7) || "combo".equals(strOptString7);
                        if (zOptBoolean && (strOptString5.trim().isEmpty() || !z14)) {
                            if (zOptBoolean3 && zOptBoolean2) {
                                return null;
                            }
                            h(sharedPreferences);
                            return Boolean.FALSE;
                        }
                        String strN0 = N0(jSONObject.optJSONArray("visiblePlanTypes"));
                        if (zOptBoolean && zOptBoolean4) {
                            z2 = zOptBoolean;
                            if ("rides".equals(strOptString8)) {
                                str = strOptString6;
                                boolean z15 = !strOptString5.isEmpty() && strOptString5.equals(sharedPreferences.getString("consumedTrialPlanId", ""));
                                str2 = strN0;
                                boolean z16 = sharedPreferences.getInt("trialRidesLeft", 1) <= 0;
                                if (z15 && z16) {
                                    j3 = 0;
                                    i2 = 0;
                                    z3 = false;
                                }
                                if (z3 || j3 <= jCurrentTimeMillis) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("serverFilters");
                                if (jSONObjectOptJSONObject != null) {
                                    fOptDouble = (float) jSONObjectOptJSONObject.optDouble("minFare", 0.0d);
                                } else {
                                    fOptDouble = 0.0f;
                                }
                                if (jSONObjectOptJSONObject != null) {
                                    fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("maxPickupKm", 0.0d);
                                } else {
                                    fOptDouble2 = 0.0f;
                                }
                                if (jSONObjectOptJSONObject != null) {
                                    fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("minDropKm", 0.0d);
                                } else {
                                    fOptDouble3 = 0.0f;
                                }
                                if (jSONObjectOptJSONObject != null) {
                                    iOptInt = jSONObjectOptJSONObject.optInt("dailyRideLimit", 0);
                                } else {
                                    iOptInt = 0;
                                }
                                jSONObjectOptJSONObject2 = jSONObject.optJSONObject("userFilters");
                                jSONObjectOptJSONObject3 = jSONObject.optJSONObject("categoryFilters");
                                if (jSONObjectOptJSONObject2 != null) {
                                    d2 = 0.0d;
                                    fOptDouble4 = (float) jSONObjectOptJSONObject2.optDouble("minFare", 0.0d);
                                } else {
                                    d2 = 0.0d;
                                    fOptDouble4 = 0.0f;
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    fOptDouble5 = (float) jSONObjectOptJSONObject2.optDouble("maxPickupKm", d2);
                                } else {
                                    fOptDouble5 = 0.0f;
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    fOptDouble6 = (float) jSONObjectOptJSONObject2.optDouble("minDropKm", d2);
                                } else {
                                    fOptDouble6 = 0.0f;
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString = jSONObjectOptJSONObject2.optString("filterMode", "distance");
                                } else {
                                    strOptString = "distance";
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString2 = jSONObjectOptJSONObject2.optString("dropKeywords", "");
                                } else {
                                    strOptString2 = "";
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    str3 = strOptString2;
                                    if (jSONObjectOptJSONObject2.optBoolean("includeBonus", true)) {
                                        z5 = false;
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        z6 = z5;
                                        z7 = jSONObjectOptJSONObject2.optBoolean("scheduleEnabled", false);
                                        if (jSONObjectOptJSONObject2 != null) {
                                            strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                                        } else {
                                            strOptString3 = "06:00";
                                        }
                                        if (jSONObjectOptJSONObject2 != null) {
                                            strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                                        } else {
                                            strOptString4 = "23:00";
                                        }
                                        jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                                        str4 = strOptString4;
                                        f2 = fOptDouble6;
                                        i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                                        f3 = fOptDouble5;
                                        iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                                        iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                                        int i5 = i2;
                                        iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                                        iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                                        editorEdit = sharedPreferences.edit();
                                        if (!z4 && zOptBoolean2) {
                                            z8 = z4;
                                            str5 = strOptString8;
                                            boolean z17 = sharedPreferences.getBoolean("appOnline", false);
                                            if (!zHas) {
                                                if (!zOptBoolean3 || z17) {
                                                    zOptBoolean3 = true;
                                                } else {
                                                    zOptBoolean3 = false;
                                                }
                                            }
                                            editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                            editorEdit.putBoolean("appOnline", zOptBoolean3);
                                            editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                            if (jSONObjectOptJSONObject4 != null) {
                                                editorEdit.putInt("referralTotal", iJ0);
                                                editorEdit.putInt("referralPending", iJ1);
                                                editorEdit.putInt("referralComplete", iJ2);
                                                editorEdit.putInt("referralEarnedDays", iJ3);
                                                editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                            }
                                            editorEdit.putString("planId", strOptString5);
                                            strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                            editorEdit.putString("planPlatforms", strO0);
                                            if ("combo".equals(strOptString7) && !P0(strO0, sharedPreferences.getString("comboFilterEditCategory", "rapido"))) {
                                                editorEdit.putString("comboFilterEditCategory", J(strO0));
                                            }
                                            editorEdit.putBoolean("isTrial", zOptBoolean4);
                                            editorEdit.putString("trialMode", str5);
                                            editorEdit.putInt("trialRideLimit", iOptInt2);
                                            editorEdit.putInt("trialRidesLeft", i5);
                                            editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                            editorEdit.putString("visiblePlanTypes", str2);
                                            if (!z8 && zOptBoolean3 && zOptBoolean2) {
                                                i4 = 0;
                                            } else {
                                                i4 = 0;
                                                editorEdit.putBoolean("autoAccept", false);
                                            }
                                            if (z8) {
                                                editorEdit.putInt("inactiveVerifyStrikes", i4);
                                                j4 = j3;
                                                editorEdit.putLong("planExpiry", j4);
                                                String string3 = sharedPreferences.getString("consumedTrialPlanId", "");
                                                if (!strOptString5.isEmpty() && !strOptString5.equals(string3)) {
                                                    editorEdit.remove("consumedTrialPlanId");
                                                }
                                                if (!str.isEmpty()) {
                                                    editorEdit.putString("planType", str);
                                                }
                                                if (!strOptString7.isEmpty()) {
                                                    editorEdit.putString("planCategory", strOptString7);
                                                    string = sharedPreferences.getString("category", "");
                                                    if (!"combo".equals(strOptString7)) {
                                                        if (!vt.g(string, strOptString7, strO0)) {
                                                            str6 = "category";
                                                            strD = D(strOptString7);
                                                        }
                                                        return null;
                                                    }
                                                    str6 = "category";
                                                    strD = "combo";
                                                    editorEdit.putString(str6, strD);
                                                }
                                            } else {
                                                j4 = j3;
                                                editorEdit.putString("planId", "");
                                                editorEdit.putLong("planExpiry", 0L);
                                                editorEdit.putString("planType", "");
                                                editorEdit.putString("planCategory", "");
                                                editorEdit.putString("planPlatforms", "");
                                                editorEdit.putBoolean("isTrial", false);
                                                editorEdit.putString("trialMode", "");
                                                editorEdit.putInt("trialRideLimit", 0);
                                                editorEdit.putInt("trialRidesLeft", 0);
                                            }
                                            editorEdit.putFloat("serverMinFare", fOptDouble);
                                            editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                            editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                            editorEdit.putInt("serverDailyLimit", iOptInt);
                                            z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                            String string4 = sharedPreferences.getString("filterSyncCategory", "");
                                            String string5 = sharedPreferences.getString("filterSyncSignature", "");
                                            String strF1 = f1(string4, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                            if (z9 && !string5.isEmpty() && string5.equals(strF1)) {
                                                editorEdit.putBoolean("filterSyncPending", false);
                                                editorEdit.putString("filterSyncCategory", "");
                                                editorEdit.putString("filterSyncSignature", "");
                                                z9 = false;
                                            }
                                            if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z || (!z10 && !z9)) {
                                                u1(editorEdit, jSONObjectOptJSONObject3);
                                                editorEdit.putFloat("minFare", fOptDouble4);
                                                editorEdit.putFloat("maxPickupKm", f3);
                                                editorEdit.putFloat("minDropKm", f2);
                                                editorEdit.putString("filterMode", D0(strOptString));
                                                editorEdit.putString("dropKeywords", str3);
                                                editorEdit.putBoolean("includeBonusInFare", z6);
                                                editorEdit.putBoolean("scheduleEnabled", z7);
                                                editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                                editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                            }
                                            synchronized (oo0.class) {
                                                if (z8 && zOptBoolean3 && zOptBoolean2) {
                                                    try {
                                                        synchronized (oo0.class) {
                                                            j5 = d;
                                                            if (j2 != j5) {
                                                            }
                                                        }
                                                        return null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                if (string2.equals(sharedPreferences.getString("userId", "")) && strL.equals(L(contextWrapper))) {
                                                    if (!z8 && zOptBoolean3 && zOptBoolean2) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    p1(contextWrapper, string2, strOptString5, z11, j4);
                                                    editorEdit.apply();
                                                    return Boolean.valueOf(z8);
                                                }
                                                return null;
                                            }
                                        }
                                        str5 = strOptString8;
                                        z8 = z4;
                                        if (!zHas) {
                                            if (zOptBoolean3) {
                                                zOptBoolean3 = true;
                                            } else {
                                                zOptBoolean3 = true;
                                            }
                                        }
                                        editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                        editorEdit.putBoolean("appOnline", zOptBoolean3);
                                        editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                        if (jSONObjectOptJSONObject4 != null) {
                                            editorEdit.putInt("referralTotal", iJ0);
                                            editorEdit.putInt("referralPending", iJ1);
                                            editorEdit.putInt("referralComplete", iJ2);
                                            editorEdit.putInt("referralEarnedDays", iJ3);
                                            editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                        }
                                        editorEdit.putString("planId", strOptString5);
                                        strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                        editorEdit.putString("planPlatforms", strO0);
                                        if ("combo".equals(strOptString7)) {
                                            editorEdit.putString("comboFilterEditCategory", J(strO0));
                                        }
                                        editorEdit.putBoolean("isTrial", zOptBoolean4);
                                        editorEdit.putString("trialMode", str5);
                                        editorEdit.putInt("trialRideLimit", iOptInt2);
                                        editorEdit.putInt("trialRidesLeft", i5);
                                        editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                        editorEdit.putString("visiblePlanTypes", str2);
                                        if (!z8) {
                                            i4 = 0;
                                            editorEdit.putBoolean("autoAccept", false);
                                        } else {
                                            i4 = 0;
                                            editorEdit.putBoolean("autoAccept", false);
                                        }
                                        if (z8) {
                                            editorEdit.putInt("inactiveVerifyStrikes", i4);
                                            j4 = j3;
                                            editorEdit.putLong("planExpiry", j4);
                                            String string6 = sharedPreferences.getString("consumedTrialPlanId", "");
                                            if (!strOptString5.isEmpty()) {
                                                editorEdit.remove("consumedTrialPlanId");
                                            }
                                            if (!str.isEmpty()) {
                                                editorEdit.putString("planType", str);
                                            }
                                            if (!strOptString7.isEmpty()) {
                                                editorEdit.putString("planCategory", strOptString7);
                                                string = sharedPreferences.getString("category", "");
                                                if (!"combo".equals(strOptString7)) {
                                                    if (!vt.g(string, strOptString7, strO0)) {
                                                        str6 = "category";
                                                        strD = D(strOptString7);
                                                    }
                                                    return null;
                                                }
                                                str6 = "category";
                                                strD = "combo";
                                                editorEdit.putString(str6, strD);
                                            }
                                        } else {
                                            j4 = j3;
                                            editorEdit.putString("planId", "");
                                            editorEdit.putLong("planExpiry", 0L);
                                            editorEdit.putString("planType", "");
                                            editorEdit.putString("planCategory", "");
                                            editorEdit.putString("planPlatforms", "");
                                            editorEdit.putBoolean("isTrial", false);
                                            editorEdit.putString("trialMode", "");
                                            editorEdit.putInt("trialRideLimit", 0);
                                            editorEdit.putInt("trialRidesLeft", 0);
                                        }
                                        editorEdit.putFloat("serverMinFare", fOptDouble);
                                        editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                        editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                        editorEdit.putInt("serverDailyLimit", iOptInt);
                                        z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                        String string7 = sharedPreferences.getString("filterSyncCategory", "");
                                        String string8 = sharedPreferences.getString("filterSyncSignature", "");
                                        String strF2 = f1(string7, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                        if (z9) {
                                            editorEdit.putBoolean("filterSyncPending", false);
                                            editorEdit.putString("filterSyncCategory", "");
                                            editorEdit.putString("filterSyncSignature", "");
                                            z9 = false;
                                        }
                                        if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z) {
                                            u1(editorEdit, jSONObjectOptJSONObject3);
                                            editorEdit.putFloat("minFare", fOptDouble4);
                                            editorEdit.putFloat("maxPickupKm", f3);
                                            editorEdit.putFloat("minDropKm", f2);
                                            editorEdit.putString("filterMode", D0(strOptString));
                                            editorEdit.putString("dropKeywords", str3);
                                            editorEdit.putBoolean("includeBonusInFare", z6);
                                            editorEdit.putBoolean("scheduleEnabled", z7);
                                            editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                            editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                        } else {
                                            u1(editorEdit, jSONObjectOptJSONObject3);
                                            editorEdit.putFloat("minFare", fOptDouble4);
                                            editorEdit.putFloat("maxPickupKm", f3);
                                            editorEdit.putFloat("minDropKm", f2);
                                            editorEdit.putString("filterMode", D0(strOptString));
                                            editorEdit.putString("dropKeywords", str3);
                                            editorEdit.putBoolean("includeBonusInFare", z6);
                                            editorEdit.putBoolean("scheduleEnabled", z7);
                                            editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                            editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                        }
                                        synchronized (oo0.class) {
                                            if (z8) {
                                                synchronized (oo0.class) {
                                                    j5 = d;
                                                    if (j2 != j5) {
                                                        return null;
                                                    }
                                                }
                                            }
                                            if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                                if (!z8) {
                                                    z11 = false;
                                                } else {
                                                    z11 = false;
                                                }
                                                p1(contextWrapper, string2, strOptString5, z11, j4);
                                                editorEdit.apply();
                                                return Boolean.valueOf(z8);
                                            }
                                            return null;
                                        }
                                    }
                                    z6 = z5;
                                    if (jSONObjectOptJSONObject2 != null) {
                                        strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                                    } else {
                                        strOptString3 = "06:00";
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                                    } else {
                                        strOptString4 = "23:00";
                                    }
                                    jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                                    str4 = strOptString4;
                                    f2 = fOptDouble6;
                                    i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                                    f3 = fOptDouble5;
                                    iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                                    iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                                    int i6 = i2;
                                    iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                                    iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                                    editorEdit = sharedPreferences.edit();
                                    if (!z4) {
                                        str5 = strOptString8;
                                        z8 = z4;
                                    } else {
                                        str5 = strOptString8;
                                        z8 = z4;
                                    }
                                    if (!zHas) {
                                        if (zOptBoolean3) {
                                            zOptBoolean3 = true;
                                        } else {
                                            zOptBoolean3 = true;
                                        }
                                    }
                                    editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                    editorEdit.putBoolean("appOnline", zOptBoolean3);
                                    editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                    if (jSONObjectOptJSONObject4 != null) {
                                        editorEdit.putInt("referralTotal", iJ0);
                                        editorEdit.putInt("referralPending", iJ1);
                                        editorEdit.putInt("referralComplete", iJ2);
                                        editorEdit.putInt("referralEarnedDays", iJ3);
                                        editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                    }
                                    editorEdit.putString("planId", strOptString5);
                                    strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                    editorEdit.putString("planPlatforms", strO0);
                                    if ("combo".equals(strOptString7)) {
                                        editorEdit.putString("comboFilterEditCategory", J(strO0));
                                    }
                                    editorEdit.putBoolean("isTrial", zOptBoolean4);
                                    editorEdit.putString("trialMode", str5);
                                    editorEdit.putInt("trialRideLimit", iOptInt2);
                                    editorEdit.putInt("trialRidesLeft", i6);
                                    editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                    editorEdit.putString("visiblePlanTypes", str2);
                                    if (!z8) {
                                        i4 = 0;
                                        editorEdit.putBoolean("autoAccept", false);
                                    } else {
                                        i4 = 0;
                                        editorEdit.putBoolean("autoAccept", false);
                                    }
                                    if (z8) {
                                        editorEdit.putInt("inactiveVerifyStrikes", i4);
                                        j4 = j3;
                                        editorEdit.putLong("planExpiry", j4);
                                        String string9 = sharedPreferences.getString("consumedTrialPlanId", "");
                                        if (!strOptString5.isEmpty()) {
                                            editorEdit.remove("consumedTrialPlanId");
                                        }
                                        if (!str.isEmpty()) {
                                            editorEdit.putString("planType", str);
                                        }
                                        if (!strOptString7.isEmpty()) {
                                            editorEdit.putString("planCategory", strOptString7);
                                            string = sharedPreferences.getString("category", "");
                                            if (!"combo".equals(strOptString7)) {
                                                if (!vt.g(string, strOptString7, strO0)) {
                                                    str6 = "category";
                                                    strD = D(strOptString7);
                                                }
                                                return null;
                                            }
                                            str6 = "category";
                                            strD = "combo";
                                            editorEdit.putString(str6, strD);
                                        }
                                    } else {
                                        j4 = j3;
                                        editorEdit.putString("planId", "");
                                        editorEdit.putLong("planExpiry", 0L);
                                        editorEdit.putString("planType", "");
                                        editorEdit.putString("planCategory", "");
                                        editorEdit.putString("planPlatforms", "");
                                        editorEdit.putBoolean("isTrial", false);
                                        editorEdit.putString("trialMode", "");
                                        editorEdit.putInt("trialRideLimit", 0);
                                        editorEdit.putInt("trialRidesLeft", 0);
                                    }
                                    editorEdit.putFloat("serverMinFare", fOptDouble);
                                    editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                    editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                    editorEdit.putInt("serverDailyLimit", iOptInt);
                                    z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                    String string10 = sharedPreferences.getString("filterSyncCategory", "");
                                    String string11 = sharedPreferences.getString("filterSyncSignature", "");
                                    String strF3 = f1(string10, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                    if (z9) {
                                        editorEdit.putBoolean("filterSyncPending", false);
                                        editorEdit.putString("filterSyncCategory", "");
                                        editorEdit.putString("filterSyncSignature", "");
                                        z9 = false;
                                    }
                                    if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z) {
                                        u1(editorEdit, jSONObjectOptJSONObject3);
                                        editorEdit.putFloat("minFare", fOptDouble4);
                                        editorEdit.putFloat("maxPickupKm", f3);
                                        editorEdit.putFloat("minDropKm", f2);
                                        editorEdit.putString("filterMode", D0(strOptString));
                                        editorEdit.putString("dropKeywords", str3);
                                        editorEdit.putBoolean("includeBonusInFare", z6);
                                        editorEdit.putBoolean("scheduleEnabled", z7);
                                        editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                        editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                    } else {
                                        u1(editorEdit, jSONObjectOptJSONObject3);
                                        editorEdit.putFloat("minFare", fOptDouble4);
                                        editorEdit.putFloat("maxPickupKm", f3);
                                        editorEdit.putFloat("minDropKm", f2);
                                        editorEdit.putString("filterMode", D0(strOptString));
                                        editorEdit.putString("dropKeywords", str3);
                                        editorEdit.putBoolean("includeBonusInFare", z6);
                                        editorEdit.putBoolean("scheduleEnabled", z7);
                                        editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                        editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                    }
                                    synchronized (oo0.class) {
                                        if (z8) {
                                            synchronized (oo0.class) {
                                                j5 = d;
                                                if (j2 != j5) {
                                                    return null;
                                                }
                                            }
                                        }
                                        if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                            if (!z8) {
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                            }
                                            p1(contextWrapper, string2, strOptString5, z11, j4);
                                            editorEdit.apply();
                                            return Boolean.valueOf(z8);
                                        }
                                        return null;
                                    }
                                }
                                str3 = strOptString2;
                                z5 = true;
                                if (jSONObjectOptJSONObject2 != null) {
                                    z6 = z5;
                                    if (jSONObjectOptJSONObject2.optBoolean("scheduleEnabled", false)) {
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                                    } else {
                                        strOptString3 = "06:00";
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                                    } else {
                                        strOptString4 = "23:00";
                                    }
                                    jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                                    str4 = strOptString4;
                                    f2 = fOptDouble6;
                                    i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                                    f3 = fOptDouble5;
                                    iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                                    iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                                    int i7 = i2;
                                    iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                                    iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                                    editorEdit = sharedPreferences.edit();
                                    if (!z4) {
                                        str5 = strOptString8;
                                        z8 = z4;
                                    } else {
                                        str5 = strOptString8;
                                        z8 = z4;
                                    }
                                    if (!zHas) {
                                        if (zOptBoolean3) {
                                            zOptBoolean3 = true;
                                        } else {
                                            zOptBoolean3 = true;
                                        }
                                    }
                                    editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                    editorEdit.putBoolean("appOnline", zOptBoolean3);
                                    editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                    if (jSONObjectOptJSONObject4 != null) {
                                        editorEdit.putInt("referralTotal", iJ0);
                                        editorEdit.putInt("referralPending", iJ1);
                                        editorEdit.putInt("referralComplete", iJ2);
                                        editorEdit.putInt("referralEarnedDays", iJ3);
                                        editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                    }
                                    editorEdit.putString("planId", strOptString5);
                                    strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                    editorEdit.putString("planPlatforms", strO0);
                                    if ("combo".equals(strOptString7)) {
                                        editorEdit.putString("comboFilterEditCategory", J(strO0));
                                    }
                                    editorEdit.putBoolean("isTrial", zOptBoolean4);
                                    editorEdit.putString("trialMode", str5);
                                    editorEdit.putInt("trialRideLimit", iOptInt2);
                                    editorEdit.putInt("trialRidesLeft", i7);
                                    editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                    editorEdit.putString("visiblePlanTypes", str2);
                                    if (!z8) {
                                        i4 = 0;
                                        editorEdit.putBoolean("autoAccept", false);
                                    } else {
                                        i4 = 0;
                                        editorEdit.putBoolean("autoAccept", false);
                                    }
                                    if (z8) {
                                        editorEdit.putInt("inactiveVerifyStrikes", i4);
                                        j4 = j3;
                                        editorEdit.putLong("planExpiry", j4);
                                        String string12 = sharedPreferences.getString("consumedTrialPlanId", "");
                                        if (!strOptString5.isEmpty()) {
                                            editorEdit.remove("consumedTrialPlanId");
                                        }
                                        if (!str.isEmpty()) {
                                            editorEdit.putString("planType", str);
                                        }
                                        if (!strOptString7.isEmpty()) {
                                            editorEdit.putString("planCategory", strOptString7);
                                            string = sharedPreferences.getString("category", "");
                                            if (!"combo".equals(strOptString7)) {
                                                if (!vt.g(string, strOptString7, strO0)) {
                                                    str6 = "category";
                                                    strD = D(strOptString7);
                                                }
                                                return null;
                                            }
                                            str6 = "category";
                                            strD = "combo";
                                            editorEdit.putString(str6, strD);
                                        }
                                    } else {
                                        j4 = j3;
                                        editorEdit.putString("planId", "");
                                        editorEdit.putLong("planExpiry", 0L);
                                        editorEdit.putString("planType", "");
                                        editorEdit.putString("planCategory", "");
                                        editorEdit.putString("planPlatforms", "");
                                        editorEdit.putBoolean("isTrial", false);
                                        editorEdit.putString("trialMode", "");
                                        editorEdit.putInt("trialRideLimit", 0);
                                        editorEdit.putInt("trialRidesLeft", 0);
                                    }
                                    editorEdit.putFloat("serverMinFare", fOptDouble);
                                    editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                    editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                    editorEdit.putInt("serverDailyLimit", iOptInt);
                                    z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                    String string13 = sharedPreferences.getString("filterSyncCategory", "");
                                    String string14 = sharedPreferences.getString("filterSyncSignature", "");
                                    String strF4 = f1(string13, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                    if (z9) {
                                        editorEdit.putBoolean("filterSyncPending", false);
                                        editorEdit.putString("filterSyncCategory", "");
                                        editorEdit.putString("filterSyncSignature", "");
                                        z9 = false;
                                    }
                                    if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z) {
                                        u1(editorEdit, jSONObjectOptJSONObject3);
                                        editorEdit.putFloat("minFare", fOptDouble4);
                                        editorEdit.putFloat("maxPickupKm", f3);
                                        editorEdit.putFloat("minDropKm", f2);
                                        editorEdit.putString("filterMode", D0(strOptString));
                                        editorEdit.putString("dropKeywords", str3);
                                        editorEdit.putBoolean("includeBonusInFare", z6);
                                        editorEdit.putBoolean("scheduleEnabled", z7);
                                        editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                        editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                    } else {
                                        u1(editorEdit, jSONObjectOptJSONObject3);
                                        editorEdit.putFloat("minFare", fOptDouble4);
                                        editorEdit.putFloat("maxPickupKm", f3);
                                        editorEdit.putFloat("minDropKm", f2);
                                        editorEdit.putString("filterMode", D0(strOptString));
                                        editorEdit.putString("dropKeywords", str3);
                                        editorEdit.putBoolean("includeBonusInFare", z6);
                                        editorEdit.putBoolean("scheduleEnabled", z7);
                                        editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                        editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                    }
                                    synchronized (oo0.class) {
                                        if (z8) {
                                            synchronized (oo0.class) {
                                                j5 = d;
                                                if (j2 != j5) {
                                                    return null;
                                                }
                                            }
                                        }
                                        if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                            if (!z8) {
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                            }
                                            p1(contextWrapper, string2, strOptString5, z11, j4);
                                            editorEdit.apply();
                                            return Boolean.valueOf(z8);
                                        }
                                        return null;
                                    }
                                }
                                z6 = z5;
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                                } else {
                                    strOptString3 = "06:00";
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                                } else {
                                    strOptString4 = "23:00";
                                }
                                jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                                str4 = strOptString4;
                                f2 = fOptDouble6;
                                i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                                f3 = fOptDouble5;
                                iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                                iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                                int i8 = i2;
                                iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                                iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                                editorEdit = sharedPreferences.edit();
                                if (!z4) {
                                    str5 = strOptString8;
                                    z8 = z4;
                                } else {
                                    str5 = strOptString8;
                                    z8 = z4;
                                }
                                if (!zHas) {
                                    if (zOptBoolean3) {
                                        zOptBoolean3 = true;
                                    } else {
                                        zOptBoolean3 = true;
                                    }
                                }
                                editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                editorEdit.putBoolean("appOnline", zOptBoolean3);
                                editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                if (jSONObjectOptJSONObject4 != null) {
                                    editorEdit.putInt("referralTotal", iJ0);
                                    editorEdit.putInt("referralPending", iJ1);
                                    editorEdit.putInt("referralComplete", iJ2);
                                    editorEdit.putInt("referralEarnedDays", iJ3);
                                    editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                }
                                editorEdit.putString("planId", strOptString5);
                                strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                editorEdit.putString("planPlatforms", strO0);
                                if ("combo".equals(strOptString7)) {
                                    editorEdit.putString("comboFilterEditCategory", J(strO0));
                                }
                                editorEdit.putBoolean("isTrial", zOptBoolean4);
                                editorEdit.putString("trialMode", str5);
                                editorEdit.putInt("trialRideLimit", iOptInt2);
                                editorEdit.putInt("trialRidesLeft", i8);
                                editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                editorEdit.putString("visiblePlanTypes", str2);
                                if (!z8) {
                                    i4 = 0;
                                    editorEdit.putBoolean("autoAccept", false);
                                } else {
                                    i4 = 0;
                                    editorEdit.putBoolean("autoAccept", false);
                                }
                                if (z8) {
                                    editorEdit.putInt("inactiveVerifyStrikes", i4);
                                    j4 = j3;
                                    editorEdit.putLong("planExpiry", j4);
                                    String string15 = sharedPreferences.getString("consumedTrialPlanId", "");
                                    if (!strOptString5.isEmpty()) {
                                        editorEdit.remove("consumedTrialPlanId");
                                    }
                                    if (!str.isEmpty()) {
                                        editorEdit.putString("planType", str);
                                    }
                                    if (!strOptString7.isEmpty()) {
                                        editorEdit.putString("planCategory", strOptString7);
                                        string = sharedPreferences.getString("category", "");
                                        if (!"combo".equals(strOptString7)) {
                                            if (!vt.g(string, strOptString7, strO0)) {
                                                str6 = "category";
                                                strD = D(strOptString7);
                                            }
                                            return null;
                                        }
                                        str6 = "category";
                                        strD = "combo";
                                        editorEdit.putString(str6, strD);
                                    }
                                } else {
                                    j4 = j3;
                                    editorEdit.putString("planId", "");
                                    editorEdit.putLong("planExpiry", 0L);
                                    editorEdit.putString("planType", "");
                                    editorEdit.putString("planCategory", "");
                                    editorEdit.putString("planPlatforms", "");
                                    editorEdit.putBoolean("isTrial", false);
                                    editorEdit.putString("trialMode", "");
                                    editorEdit.putInt("trialRideLimit", 0);
                                    editorEdit.putInt("trialRidesLeft", 0);
                                }
                                editorEdit.putFloat("serverMinFare", fOptDouble);
                                editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                editorEdit.putInt("serverDailyLimit", iOptInt);
                                z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                String string16 = sharedPreferences.getString("filterSyncCategory", "");
                                String string17 = sharedPreferences.getString("filterSyncSignature", "");
                                String strF5 = f1(string16, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                if (z9) {
                                    editorEdit.putBoolean("filterSyncPending", false);
                                    editorEdit.putString("filterSyncCategory", "");
                                    editorEdit.putString("filterSyncSignature", "");
                                    z9 = false;
                                }
                                if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z) {
                                    u1(editorEdit, jSONObjectOptJSONObject3);
                                    editorEdit.putFloat("minFare", fOptDouble4);
                                    editorEdit.putFloat("maxPickupKm", f3);
                                    editorEdit.putFloat("minDropKm", f2);
                                    editorEdit.putString("filterMode", D0(strOptString));
                                    editorEdit.putString("dropKeywords", str3);
                                    editorEdit.putBoolean("includeBonusInFare", z6);
                                    editorEdit.putBoolean("scheduleEnabled", z7);
                                    editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                    editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                } else {
                                    u1(editorEdit, jSONObjectOptJSONObject3);
                                    editorEdit.putFloat("minFare", fOptDouble4);
                                    editorEdit.putFloat("maxPickupKm", f3);
                                    editorEdit.putFloat("minDropKm", f2);
                                    editorEdit.putString("filterMode", D0(strOptString));
                                    editorEdit.putString("dropKeywords", str3);
                                    editorEdit.putBoolean("includeBonusInFare", z6);
                                    editorEdit.putBoolean("scheduleEnabled", z7);
                                    editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                    editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                }
                                synchronized (oo0.class) {
                                    if (z8) {
                                        synchronized (oo0.class) {
                                            j5 = d;
                                            if (j2 != j5) {
                                                return null;
                                            }
                                        }
                                    }
                                    if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                        if (!z8) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        p1(contextWrapper, string2, strOptString5, z11, j4);
                                        editorEdit.apply();
                                        return Boolean.valueOf(z8);
                                    }
                                    return null;
                                }
                            }
                            str = strOptString6;
                            str2 = strN0;
                        } else {
                            str = strOptString6;
                            str2 = strN0;
                            z2 = zOptBoolean;
                        }
                        j3 = jOptLong;
                        z3 = z2;
                        i2 = iOptInt3;
                        if (z3) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("serverFilters");
                        if (jSONObjectOptJSONObject != null) {
                            fOptDouble = (float) jSONObjectOptJSONObject.optDouble("minFare", 0.0d);
                        } else {
                            fOptDouble = 0.0f;
                        }
                        if (jSONObjectOptJSONObject != null) {
                            fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("maxPickupKm", 0.0d);
                        } else {
                            fOptDouble2 = 0.0f;
                        }
                        if (jSONObjectOptJSONObject != null) {
                            fOptDouble3 = (float) jSONObjectOptJSONObject.optDouble("minDropKm", 0.0d);
                        } else {
                            fOptDouble3 = 0.0f;
                        }
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt = jSONObjectOptJSONObject.optInt("dailyRideLimit", 0);
                        } else {
                            iOptInt = 0;
                        }
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("userFilters");
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("categoryFilters");
                        if (jSONObjectOptJSONObject2 != null) {
                            d2 = 0.0d;
                            fOptDouble4 = (float) jSONObjectOptJSONObject2.optDouble("minFare", 0.0d);
                        } else {
                            d2 = 0.0d;
                            fOptDouble4 = 0.0f;
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            fOptDouble5 = (float) jSONObjectOptJSONObject2.optDouble("maxPickupKm", d2);
                        } else {
                            fOptDouble5 = 0.0f;
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            fOptDouble6 = (float) jSONObjectOptJSONObject2.optDouble("minDropKm", d2);
                        } else {
                            fOptDouble6 = 0.0f;
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString = jSONObjectOptJSONObject2.optString("filterMode", "distance");
                        } else {
                            strOptString = "distance";
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString2 = jSONObjectOptJSONObject2.optString("dropKeywords", "");
                        } else {
                            strOptString2 = "";
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            str3 = strOptString2;
                            if (jSONObjectOptJSONObject2.optBoolean("includeBonus", true)) {
                                z5 = false;
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                z6 = z5;
                                if (jSONObjectOptJSONObject2.optBoolean("scheduleEnabled", false)) {
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                                } else {
                                    strOptString3 = "06:00";
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                                } else {
                                    strOptString4 = "23:00";
                                }
                                jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                                str4 = strOptString4;
                                f2 = fOptDouble6;
                                i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                                f3 = fOptDouble5;
                                iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                                iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                                int i9 = i2;
                                iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                                iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                                editorEdit = sharedPreferences.edit();
                                if (!z4) {
                                    str5 = strOptString8;
                                    z8 = z4;
                                } else {
                                    str5 = strOptString8;
                                    z8 = z4;
                                }
                                if (!zHas) {
                                    if (zOptBoolean3) {
                                        zOptBoolean3 = true;
                                    } else {
                                        zOptBoolean3 = true;
                                    }
                                }
                                editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                editorEdit.putBoolean("appOnline", zOptBoolean3);
                                editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                                if (jSONObjectOptJSONObject4 != null) {
                                    editorEdit.putInt("referralTotal", iJ0);
                                    editorEdit.putInt("referralPending", iJ1);
                                    editorEdit.putInt("referralComplete", iJ2);
                                    editorEdit.putInt("referralEarnedDays", iJ3);
                                    editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                                }
                                editorEdit.putString("planId", strOptString5);
                                strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                                editorEdit.putString("planPlatforms", strO0);
                                if ("combo".equals(strOptString7)) {
                                    editorEdit.putString("comboFilterEditCategory", J(strO0));
                                }
                                editorEdit.putBoolean("isTrial", zOptBoolean4);
                                editorEdit.putString("trialMode", str5);
                                editorEdit.putInt("trialRideLimit", iOptInt2);
                                editorEdit.putInt("trialRidesLeft", i9);
                                editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                                editorEdit.putString("visiblePlanTypes", str2);
                                if (!z8) {
                                    i4 = 0;
                                    editorEdit.putBoolean("autoAccept", false);
                                } else {
                                    i4 = 0;
                                    editorEdit.putBoolean("autoAccept", false);
                                }
                                if (z8) {
                                    editorEdit.putInt("inactiveVerifyStrikes", i4);
                                    j4 = j3;
                                    editorEdit.putLong("planExpiry", j4);
                                    String string18 = sharedPreferences.getString("consumedTrialPlanId", "");
                                    if (!strOptString5.isEmpty()) {
                                        editorEdit.remove("consumedTrialPlanId");
                                    }
                                    if (!str.isEmpty()) {
                                        editorEdit.putString("planType", str);
                                    }
                                    if (!strOptString7.isEmpty()) {
                                        editorEdit.putString("planCategory", strOptString7);
                                        string = sharedPreferences.getString("category", "");
                                        if (!"combo".equals(strOptString7)) {
                                            if (!vt.g(string, strOptString7, strO0)) {
                                                str6 = "category";
                                                strD = D(strOptString7);
                                            }
                                            return null;
                                        }
                                        str6 = "category";
                                        strD = "combo";
                                        editorEdit.putString(str6, strD);
                                    }
                                } else {
                                    j4 = j3;
                                    editorEdit.putString("planId", "");
                                    editorEdit.putLong("planExpiry", 0L);
                                    editorEdit.putString("planType", "");
                                    editorEdit.putString("planCategory", "");
                                    editorEdit.putString("planPlatforms", "");
                                    editorEdit.putBoolean("isTrial", false);
                                    editorEdit.putString("trialMode", "");
                                    editorEdit.putInt("trialRideLimit", 0);
                                    editorEdit.putInt("trialRidesLeft", 0);
                                }
                                editorEdit.putFloat("serverMinFare", fOptDouble);
                                editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                                editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                                editorEdit.putInt("serverDailyLimit", iOptInt);
                                z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                                String string19 = sharedPreferences.getString("filterSyncCategory", "");
                                String string110 = sharedPreferences.getString("filterSyncSignature", "");
                                String strF6 = f1(string19, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                                if (z9) {
                                    editorEdit.putBoolean("filterSyncPending", false);
                                    editorEdit.putString("filterSyncCategory", "");
                                    editorEdit.putString("filterSyncSignature", "");
                                    z9 = false;
                                }
                                if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z) {
                                    u1(editorEdit, jSONObjectOptJSONObject3);
                                    editorEdit.putFloat("minFare", fOptDouble4);
                                    editorEdit.putFloat("maxPickupKm", f3);
                                    editorEdit.putFloat("minDropKm", f2);
                                    editorEdit.putString("filterMode", D0(strOptString));
                                    editorEdit.putString("dropKeywords", str3);
                                    editorEdit.putBoolean("includeBonusInFare", z6);
                                    editorEdit.putBoolean("scheduleEnabled", z7);
                                    editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                    editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                } else {
                                    u1(editorEdit, jSONObjectOptJSONObject3);
                                    editorEdit.putFloat("minFare", fOptDouble4);
                                    editorEdit.putFloat("maxPickupKm", f3);
                                    editorEdit.putFloat("minDropKm", f2);
                                    editorEdit.putString("filterMode", D0(strOptString));
                                    editorEdit.putString("dropKeywords", str3);
                                    editorEdit.putBoolean("includeBonusInFare", z6);
                                    editorEdit.putBoolean("scheduleEnabled", z7);
                                    editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                    editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                                }
                                synchronized (oo0.class) {
                                    if (z8) {
                                        synchronized (oo0.class) {
                                            j5 = d;
                                            if (j2 != j5) {
                                                return null;
                                            }
                                        }
                                    }
                                    if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                        if (!z8) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        p1(contextWrapper, string2, strOptString5, z11, j4);
                                        editorEdit.apply();
                                        return Boolean.valueOf(z8);
                                    }
                                    return null;
                                }
                            }
                            z6 = z5;
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                            } else {
                                strOptString3 = "06:00";
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                            } else {
                                strOptString4 = "23:00";
                            }
                            jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                            str4 = strOptString4;
                            f2 = fOptDouble6;
                            i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                            f3 = fOptDouble5;
                            iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                            iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                            int i10 = i2;
                            iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                            iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                            editorEdit = sharedPreferences.edit();
                            if (!z4) {
                                str5 = strOptString8;
                                z8 = z4;
                            } else {
                                str5 = strOptString8;
                                z8 = z4;
                            }
                            if (!zHas) {
                                if (zOptBoolean3) {
                                    zOptBoolean3 = true;
                                } else {
                                    zOptBoolean3 = true;
                                }
                            }
                            editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                            editorEdit.putBoolean("appOnline", zOptBoolean3);
                            editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                            if (jSONObjectOptJSONObject4 != null) {
                                editorEdit.putInt("referralTotal", iJ0);
                                editorEdit.putInt("referralPending", iJ1);
                                editorEdit.putInt("referralComplete", iJ2);
                                editorEdit.putInt("referralEarnedDays", iJ3);
                                editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                            }
                            editorEdit.putString("planId", strOptString5);
                            strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                            editorEdit.putString("planPlatforms", strO0);
                            if ("combo".equals(strOptString7)) {
                                editorEdit.putString("comboFilterEditCategory", J(strO0));
                            }
                            editorEdit.putBoolean("isTrial", zOptBoolean4);
                            editorEdit.putString("trialMode", str5);
                            editorEdit.putInt("trialRideLimit", iOptInt2);
                            editorEdit.putInt("trialRidesLeft", i10);
                            editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                            editorEdit.putString("visiblePlanTypes", str2);
                            if (!z8) {
                                i4 = 0;
                                editorEdit.putBoolean("autoAccept", false);
                            } else {
                                i4 = 0;
                                editorEdit.putBoolean("autoAccept", false);
                            }
                            if (z8) {
                                editorEdit.putInt("inactiveVerifyStrikes", i4);
                                j4 = j3;
                                editorEdit.putLong("planExpiry", j4);
                                String string111 = sharedPreferences.getString("consumedTrialPlanId", "");
                                if (!strOptString5.isEmpty()) {
                                    editorEdit.remove("consumedTrialPlanId");
                                }
                                if (!str.isEmpty()) {
                                    editorEdit.putString("planType", str);
                                }
                                if (!strOptString7.isEmpty()) {
                                    editorEdit.putString("planCategory", strOptString7);
                                    string = sharedPreferences.getString("category", "");
                                    if (!"combo".equals(strOptString7)) {
                                        if (!vt.g(string, strOptString7, strO0)) {
                                            str6 = "category";
                                            strD = D(strOptString7);
                                        }
                                        return null;
                                    }
                                    str6 = "category";
                                    strD = "combo";
                                    editorEdit.putString(str6, strD);
                                }
                            } else {
                                j4 = j3;
                                editorEdit.putString("planId", "");
                                editorEdit.putLong("planExpiry", 0L);
                                editorEdit.putString("planType", "");
                                editorEdit.putString("planCategory", "");
                                editorEdit.putString("planPlatforms", "");
                                editorEdit.putBoolean("isTrial", false);
                                editorEdit.putString("trialMode", "");
                                editorEdit.putInt("trialRideLimit", 0);
                                editorEdit.putInt("trialRidesLeft", 0);
                            }
                            editorEdit.putFloat("serverMinFare", fOptDouble);
                            editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                            editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                            editorEdit.putInt("serverDailyLimit", iOptInt);
                            z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                            String string112 = sharedPreferences.getString("filterSyncCategory", "");
                            String string113 = sharedPreferences.getString("filterSyncSignature", "");
                            String strF7 = f1(string112, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                            if (z9) {
                                editorEdit.putBoolean("filterSyncPending", false);
                                editorEdit.putString("filterSyncCategory", "");
                                editorEdit.putString("filterSyncSignature", "");
                                z9 = false;
                            }
                            if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z) {
                                u1(editorEdit, jSONObjectOptJSONObject3);
                                editorEdit.putFloat("minFare", fOptDouble4);
                                editorEdit.putFloat("maxPickupKm", f3);
                                editorEdit.putFloat("minDropKm", f2);
                                editorEdit.putString("filterMode", D0(strOptString));
                                editorEdit.putString("dropKeywords", str3);
                                editorEdit.putBoolean("includeBonusInFare", z6);
                                editorEdit.putBoolean("scheduleEnabled", z7);
                                editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                            } else {
                                u1(editorEdit, jSONObjectOptJSONObject3);
                                editorEdit.putFloat("minFare", fOptDouble4);
                                editorEdit.putFloat("maxPickupKm", f3);
                                editorEdit.putFloat("minDropKm", f2);
                                editorEdit.putString("filterMode", D0(strOptString));
                                editorEdit.putString("dropKeywords", str3);
                                editorEdit.putBoolean("includeBonusInFare", z6);
                                editorEdit.putBoolean("scheduleEnabled", z7);
                                editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                            }
                            synchronized (oo0.class) {
                                if (z8) {
                                    synchronized (oo0.class) {
                                        j5 = d;
                                        if (j2 != j5) {
                                            return null;
                                        }
                                    }
                                }
                                if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                    if (!z8) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    p1(contextWrapper, string2, strOptString5, z11, j4);
                                    editorEdit.apply();
                                    return Boolean.valueOf(z8);
                                }
                                return null;
                            }
                        }
                        str3 = strOptString2;
                        z5 = true;
                        if (jSONObjectOptJSONObject2 != null) {
                            z6 = z5;
                            if (jSONObjectOptJSONObject2.optBoolean("scheduleEnabled", false)) {
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                            } else {
                                strOptString3 = "06:00";
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                            } else {
                                strOptString4 = "23:00";
                            }
                            jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                            str4 = strOptString4;
                            f2 = fOptDouble6;
                            i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                            f3 = fOptDouble5;
                            iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                            iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                            int i11 = i2;
                            iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                            iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                            editorEdit = sharedPreferences.edit();
                            if (!z4) {
                                str5 = strOptString8;
                                z8 = z4;
                            } else {
                                str5 = strOptString8;
                                z8 = z4;
                            }
                            if (!zHas) {
                                if (zOptBoolean3) {
                                    zOptBoolean3 = true;
                                } else {
                                    zOptBoolean3 = true;
                                }
                            }
                            editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                            editorEdit.putBoolean("appOnline", zOptBoolean3);
                            editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                            if (jSONObjectOptJSONObject4 != null) {
                                editorEdit.putInt("referralTotal", iJ0);
                                editorEdit.putInt("referralPending", iJ1);
                                editorEdit.putInt("referralComplete", iJ2);
                                editorEdit.putInt("referralEarnedDays", iJ3);
                                editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                            }
                            editorEdit.putString("planId", strOptString5);
                            strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                            editorEdit.putString("planPlatforms", strO0);
                            if ("combo".equals(strOptString7)) {
                                editorEdit.putString("comboFilterEditCategory", J(strO0));
                            }
                            editorEdit.putBoolean("isTrial", zOptBoolean4);
                            editorEdit.putString("trialMode", str5);
                            editorEdit.putInt("trialRideLimit", iOptInt2);
                            editorEdit.putInt("trialRidesLeft", i11);
                            editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                            editorEdit.putString("visiblePlanTypes", str2);
                            if (!z8) {
                                i4 = 0;
                                editorEdit.putBoolean("autoAccept", false);
                            } else {
                                i4 = 0;
                                editorEdit.putBoolean("autoAccept", false);
                            }
                            if (z8) {
                                editorEdit.putInt("inactiveVerifyStrikes", i4);
                                j4 = j3;
                                editorEdit.putLong("planExpiry", j4);
                                String string114 = sharedPreferences.getString("consumedTrialPlanId", "");
                                if (!strOptString5.isEmpty()) {
                                    editorEdit.remove("consumedTrialPlanId");
                                }
                                if (!str.isEmpty()) {
                                    editorEdit.putString("planType", str);
                                }
                                if (!strOptString7.isEmpty()) {
                                    editorEdit.putString("planCategory", strOptString7);
                                    string = sharedPreferences.getString("category", "");
                                    if (!"combo".equals(strOptString7)) {
                                        if (!vt.g(string, strOptString7, strO0)) {
                                            str6 = "category";
                                            strD = D(strOptString7);
                                        }
                                        return null;
                                    }
                                    str6 = "category";
                                    strD = "combo";
                                    editorEdit.putString(str6, strD);
                                }
                            } else {
                                j4 = j3;
                                editorEdit.putString("planId", "");
                                editorEdit.putLong("planExpiry", 0L);
                                editorEdit.putString("planType", "");
                                editorEdit.putString("planCategory", "");
                                editorEdit.putString("planPlatforms", "");
                                editorEdit.putBoolean("isTrial", false);
                                editorEdit.putString("trialMode", "");
                                editorEdit.putInt("trialRideLimit", 0);
                                editorEdit.putInt("trialRidesLeft", 0);
                            }
                            editorEdit.putFloat("serverMinFare", fOptDouble);
                            editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                            editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                            editorEdit.putInt("serverDailyLimit", iOptInt);
                            z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                            String string115 = sharedPreferences.getString("filterSyncCategory", "");
                            String string116 = sharedPreferences.getString("filterSyncSignature", "");
                            String strF8 = f1(string115, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                            if (z9) {
                                editorEdit.putBoolean("filterSyncPending", false);
                                editorEdit.putString("filterSyncCategory", "");
                                editorEdit.putString("filterSyncSignature", "");
                                z9 = false;
                            }
                            if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z) {
                                u1(editorEdit, jSONObjectOptJSONObject3);
                                editorEdit.putFloat("minFare", fOptDouble4);
                                editorEdit.putFloat("maxPickupKm", f3);
                                editorEdit.putFloat("minDropKm", f2);
                                editorEdit.putString("filterMode", D0(strOptString));
                                editorEdit.putString("dropKeywords", str3);
                                editorEdit.putBoolean("includeBonusInFare", z6);
                                editorEdit.putBoolean("scheduleEnabled", z7);
                                editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                            } else {
                                u1(editorEdit, jSONObjectOptJSONObject3);
                                editorEdit.putFloat("minFare", fOptDouble4);
                                editorEdit.putFloat("maxPickupKm", f3);
                                editorEdit.putFloat("minDropKm", f2);
                                editorEdit.putString("filterMode", D0(strOptString));
                                editorEdit.putString("dropKeywords", str3);
                                editorEdit.putBoolean("includeBonusInFare", z6);
                                editorEdit.putBoolean("scheduleEnabled", z7);
                                editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                                editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                            }
                            synchronized (oo0.class) {
                                if (z8) {
                                    synchronized (oo0.class) {
                                        j5 = d;
                                        if (j2 != j5) {
                                            return null;
                                        }
                                    }
                                }
                                if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                    if (!z8) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    p1(contextWrapper, string2, strOptString5, z11, j4);
                                    editorEdit.apply();
                                    return Boolean.valueOf(z8);
                                }
                                return null;
                            }
                        }
                        z6 = z5;
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString3 = jSONObjectOptJSONObject2.optString("scheduleStart", "06:00");
                        } else {
                            strOptString3 = "06:00";
                        }
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString4 = jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00");
                        } else {
                            strOptString4 = "23:00";
                        }
                        jSONObjectOptJSONObject4 = jSONObject.optJSONObject("referralStats");
                        str4 = strOptString4;
                        f2 = fOptDouble6;
                        i3 = sharedPreferences.getInt("referralEarnedDays", 0);
                        f3 = fOptDouble5;
                        iJ0 = J0(jSONObjectOptJSONObject4, "referralTotal", "total", "totalReferrals", "referredCount");
                        iJ1 = J0(jSONObjectOptJSONObject4, "referralPending", "pending", "pendingReferrals", "pendingCount");
                        int i12 = i2;
                        iJ2 = J0(jSONObjectOptJSONObject4, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                        iJ3 = J0(jSONObjectOptJSONObject4, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                        editorEdit = sharedPreferences.edit();
                        if (!z4) {
                            str5 = strOptString8;
                            z8 = z4;
                        } else {
                            str5 = strOptString8;
                            z8 = z4;
                        }
                        if (!zHas) {
                            if (zOptBoolean3) {
                                zOptBoolean3 = true;
                            } else {
                                zOptBoolean3 = true;
                            }
                        }
                        editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                        editorEdit.putBoolean("appOnline", zOptBoolean3);
                        editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean2);
                        if (jSONObjectOptJSONObject4 != null) {
                            editorEdit.putInt("referralTotal", iJ0);
                            editorEdit.putInt("referralPending", iJ1);
                            editorEdit.putInt("referralComplete", iJ2);
                            editorEdit.putInt("referralEarnedDays", iJ3);
                            editorEdit.putInt("referralLastRewardDays", Math.max(0, iJ3 - i3));
                        }
                        editorEdit.putString("planId", strOptString5);
                        strO0 = O0(jSONObject.optJSONArray("planPlatforms"));
                        editorEdit.putString("planPlatforms", strO0);
                        if ("combo".equals(strOptString7)) {
                            editorEdit.putString("comboFilterEditCategory", J(strO0));
                        }
                        editorEdit.putBoolean("isTrial", zOptBoolean4);
                        editorEdit.putString("trialMode", str5);
                        editorEdit.putInt("trialRideLimit", iOptInt2);
                        editorEdit.putInt("trialRidesLeft", i12);
                        editorEdit.putBoolean("rejectModeAllowed", zOptBoolean5);
                        editorEdit.putString("visiblePlanTypes", str2);
                        if (!z8) {
                            i4 = 0;
                            editorEdit.putBoolean("autoAccept", false);
                        } else {
                            i4 = 0;
                            editorEdit.putBoolean("autoAccept", false);
                        }
                        if (z8) {
                            editorEdit.putInt("inactiveVerifyStrikes", i4);
                            j4 = j3;
                            editorEdit.putLong("planExpiry", j4);
                            String string117 = sharedPreferences.getString("consumedTrialPlanId", "");
                            if (!strOptString5.isEmpty()) {
                                editorEdit.remove("consumedTrialPlanId");
                            }
                            if (!str.isEmpty()) {
                                editorEdit.putString("planType", str);
                            }
                            if (!strOptString7.isEmpty()) {
                                editorEdit.putString("planCategory", strOptString7);
                                string = sharedPreferences.getString("category", "");
                                if (!"combo".equals(strOptString7)) {
                                    if (!vt.g(string, strOptString7, strO0)) {
                                        str6 = "category";
                                        strD = D(strOptString7);
                                    }
                                    return null;
                                }
                                str6 = "category";
                                strD = "combo";
                                editorEdit.putString(str6, strD);
                            }
                        } else {
                            j4 = j3;
                            editorEdit.putString("planId", "");
                            editorEdit.putLong("planExpiry", 0L);
                            editorEdit.putString("planType", "");
                            editorEdit.putString("planCategory", "");
                            editorEdit.putString("planPlatforms", "");
                            editorEdit.putBoolean("isTrial", false);
                            editorEdit.putString("trialMode", "");
                            editorEdit.putInt("trialRideLimit", 0);
                            editorEdit.putInt("trialRidesLeft", 0);
                        }
                        editorEdit.putFloat("serverMinFare", fOptDouble);
                        editorEdit.putFloat("serverMaxPickupKm", fOptDouble2);
                        editorEdit.putFloat("serverMinDropKm", fOptDouble3);
                        editorEdit.putInt("serverDailyLimit", iOptInt);
                        z9 = sharedPreferences.getBoolean("filterSyncPending", false);
                        String string118 = sharedPreferences.getString("filterSyncCategory", "");
                        String string119 = sharedPreferences.getString("filterSyncSignature", "");
                        String strF9 = f1(string118, jSONObjectOptJSONObject3, jSONObjectOptJSONObject2);
                        if (z9) {
                            editorEdit.putBoolean("filterSyncPending", false);
                            editorEdit.putString("filterSyncCategory", "");
                            editorEdit.putString("filterSyncSignature", "");
                            z9 = false;
                        }
                        if (System.currentTimeMillis() - sharedPreferences.getLong("localFilterSavedAt", 0L) < 600000) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z) {
                            u1(editorEdit, jSONObjectOptJSONObject3);
                            editorEdit.putFloat("minFare", fOptDouble4);
                            editorEdit.putFloat("maxPickupKm", f3);
                            editorEdit.putFloat("minDropKm", f2);
                            editorEdit.putString("filterMode", D0(strOptString));
                            editorEdit.putString("dropKeywords", str3);
                            editorEdit.putBoolean("includeBonusInFare", z6);
                            editorEdit.putBoolean("scheduleEnabled", z7);
                            editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                            editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                        } else {
                            u1(editorEdit, jSONObjectOptJSONObject3);
                            editorEdit.putFloat("minFare", fOptDouble4);
                            editorEdit.putFloat("maxPickupKm", f3);
                            editorEdit.putFloat("minDropKm", f2);
                            editorEdit.putString("filterMode", D0(strOptString));
                            editorEdit.putString("dropKeywords", str3);
                            editorEdit.putBoolean("includeBonusInFare", z6);
                            editorEdit.putBoolean("scheduleEnabled", z7);
                            editorEdit.putString("scheduleStart", E0(strOptString3, "06:00"));
                            editorEdit.putString("scheduleEnd", E0(str4, "23:00"));
                        }
                        synchronized (oo0.class) {
                            if (z8) {
                                synchronized (oo0.class) {
                                    j5 = d;
                                    if (j2 != j5) {
                                        return null;
                                    }
                                }
                            }
                            if (string2.equals(sharedPreferences.getString("userId", ""))) {
                                if (!z8) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                p1(contextWrapper, string2, strOptString5, z11, j4);
                                editorEdit.apply();
                                return Boolean.valueOf(z8);
                            }
                            return null;
                        }
                    }
                    httpURLConnectionA.disconnect();
                    d1();
                    s(contextWrapper);
                    SharedPreferences.Editor editorPutBoolean = sharedPreferences.edit().putBoolean("loggedIn", false).putBoolean("autoAccept", false).putBoolean("appOnline", false).putBoolean("autoAcceptAllowed", false);
                    long j6 = sharedPreferences.getLong("planExpiry", 0L);
                    if (sharedPreferences.getString("planId", "").trim().isEmpty() || j6 <= System.currentTimeMillis()) {
                        editorPutBoolean.putString("planId", "").putLong("planExpiry", 0L).putString("planType", "").putString("planCategory", "").putBoolean("isTrial", false).putString("trialMode", "").putInt("trialRideLimit", 0).putInt("trialRidesLeft", 0);
                    }
                    editorPutBoolean.apply();
                    return Boolean.FALSE;
                }
                httpURLConnectionA.disconnect();
                return null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static String r(CharSequence charSequence) {
        int iDigit;
        if (charSequence == null) {
            return "";
        }
        String string = charSequence.toString();
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) >= 128) {
                StringBuilder sb = new StringBuilder(string.length());
                for (int i3 = 0; i3 < string.length(); i3++) {
                    char cCharAt = string.charAt(i3);
                    int type = Character.getType(cCharAt);
                    if (type != 16) {
                        if (type == 9 && (iDigit = Character.digit(cCharAt, 10)) >= 0) {
                            cCharAt = (char) (iDigit + 48);
                        } else if (Character.isSpaceChar(cCharAt)) {
                            cCharAt = ' ';
                        }
                        sb.append(cCharAt);
                    }
                }
                return sb.toString();
            }
        }
        return string;
    }

    public static boolean r0(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream == null) {
                if (errorStream != null) {
                    errorStream.close();
                }
                return false;
            }
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(errorStream, StandardCharsets.UTF_8);
                try {
                    char[] cArr = new char[1024];
                    int i2 = 0;
                    while (i2 < 1024) {
                        int i3 = inputStreamReader.read(cArr, i2, 1024 - i2);
                        if (i3 <= 0) {
                            break;
                        }
                        i2 += i3;
                    }
                    if (i2 == 1024) {
                        inputStreamReader.close();
                        errorStream.close();
                        return false;
                    }
                    JSONObject jSONObject = new JSONObject(new String(cArr, 0, i2));
                    boolean z = "user_not_found".equals(jSONObject.optString("planAuthFailure")) || "User not found".equals(jSONObject.optString("error"));
                    inputStreamReader.close();
                    errorStream.close();
                    return z;
                } catch (Throwable th) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                errorStream.close();
                throw th3;
            }
            try {
                errorStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String[] r1(String str) {
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1320380160:
                if (str.equals("oneplus")) {
                    b2 = 0;
                }
                break;
            case -934971466:
                if (str.equals("realme")) {
                    b2 = 1;
                }
                break;
            case -759499589:
                if (str.equals("xiaomi")) {
                    b2 = 2;
                }
                break;
            case 3418016:
                if (str.equals("oppo")) {
                    b2 = 3;
                }
                break;
            case 3620012:
                if (str.equals("vivo")) {
                    b2 = 4;
                }
                break;
        }
        if (b2 != 0 && b2 != 1) {
            if (b2 == 2) {
                return new String[]{"OS version", "MIUI version", "HyperOS version"};
            }
            if (b2 != 3) {
                return b2 != 4 ? new String[]{"Build number"} : new String[]{"Software version number", "Software version", "Version number", "Build number"};
            }
        }
        return new String[]{"Build number", "Version No.", "Version number"};
    }

    public static void s(Context context) {
        q = null;
        r = null;
        context.getSharedPreferences("fc_prefs", 0).edit().remove("secureSessionToken").remove("sessionToken").apply();
    }

    public static String s0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.BRAND;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(" ");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str3 : lowerCase.split("[^a-z0-9]+")) {
            if (!str3.isEmpty()) {
                linkedHashSet.add(str3);
            }
        }
        if (linkedHashSet.contains("samsung")) {
            return "samsung";
        }
        if (linkedHashSet.contains("xiaomi") || linkedHashSet.contains("redmi") || linkedHashSet.contains("poco")) {
            return "xiaomi";
        }
        if (linkedHashSet.contains("realme")) {
            return "realme";
        }
        if (linkedHashSet.contains("oneplus")) {
            return "oneplus";
        }
        if (linkedHashSet.contains("oppo")) {
            return "oppo";
        }
        if (linkedHashSet.contains("vivo") || linkedHashSet.contains("iqoo")) {
            return "vivo";
        }
        if (linkedHashSet.contains("huawei")) {
            return "huawei";
        }
        if (linkedHashSet.contains("honor")) {
            return "honor";
        }
        if (linkedHashSet.contains("infinix") || linkedHashSet.contains("tecno") || linkedHashSet.contains("itel") || linkedHashSet.contains("transsion")) {
            return "transsion";
        }
        if (linkedHashSet.contains("motorola") || linkedHashSet.contains("lenovo")) {
            return "motorola";
        }
        if (linkedHashSet.contains("asus")) {
            return "asus";
        }
        if (linkedHashSet.contains("nothing")) {
            return "nothing";
        }
        if (linkedHashSet.contains("google")) {
            return "google";
        }
        if (linkedHashSet.contains("nokia") || linkedHashSet.contains("hmd")) {
            return "nokia";
        }
        return linkedHashSet.contains("sony") ? "sony" : "other";
    }

    public static void s1(int i2, xd xdVar, md mdVar) {
        hd hdVar;
        hd hdVar2;
        hd hdVar3;
        hd hdVar4;
        hd hdVar5;
        if (xdVar.n) {
            return;
        }
        if (!(xdVar instanceof yd) && xdVar.A() && l(xdVar)) {
            yd.W(xdVar, mdVar, new n8());
        }
        hd hdVarJ = xdVar.j(3);
        hd hdVarJ2 = xdVar.j(5);
        int iD = hdVarJ.d();
        int iD2 = hdVarJ2.d();
        HashSet<hd> hashSet = hdVarJ.a;
        if (hashSet != null && hdVarJ.c) {
            for (hd hdVar6 : hashSet) {
                xd xdVar2 = hdVar6.d;
                int i3 = i2 + 1;
                boolean zL = l(xdVar2);
                if (xdVar2.A() && zL) {
                    yd.W(xdVar2, mdVar, new n8());
                }
                hd hdVar7 = xdVar2.J;
                hd hdVar8 = xdVar2.L;
                boolean z = (hdVar6 == hdVar7 && (hdVar5 = hdVar8.f) != null && hdVar5.c) || (hdVar6 == hdVar8 && (hdVar4 = hdVar7.f) != null && hdVar4.c);
                int i4 = xdVar2.p0[1];
                if (i4 != 3 || zL) {
                    if (!xdVar2.A()) {
                        if (hdVar6 == hdVar7 && hdVar8.f == null) {
                            int iE = hdVar7.e() + iD;
                            xdVar2.L(iE, xdVar2.l() + iE);
                        } else if (hdVar6 == hdVar8 && hdVar7.f == null) {
                            int iE2 = iD - hdVar8.e();
                            xdVar2.L(iE2 - xdVar2.l(), iE2);
                        } else if (z && !xdVar2.z()) {
                            k1(i3, xdVar2, mdVar);
                        }
                        s1(i3, xdVar2, mdVar);
                    }
                } else if (i4 == 3 && xdVar2.y >= 0 && xdVar2.f59x >= 0 && (xdVar2.g0 == 8 || (xdVar2.s == 0 && xdVar2.W == 0.0f))) {
                    if (!xdVar2.z() && !xdVar2.F && z && !xdVar2.z()) {
                        l1(i3, xdVar, mdVar, xdVar2);
                    }
                }
            }
        }
        if (xdVar instanceof rp) {
            return;
        }
        HashSet<hd> hashSet2 = hdVarJ2.a;
        if (hashSet2 != null && hdVarJ2.c) {
            for (hd hdVar9 : hashSet2) {
                xd xdVar3 = hdVar9.d;
                int i5 = i2 + 1;
                boolean zL2 = l(xdVar3);
                if (xdVar3.A() && zL2) {
                    yd.W(xdVar3, mdVar, new n8());
                }
                hd hdVar10 = xdVar3.J;
                hd hdVar11 = xdVar3.L;
                boolean z2 = (hdVar9 == hdVar10 && (hdVar3 = hdVar11.f) != null && hdVar3.c) || (hdVar9 == hdVar11 && (hdVar2 = hdVar10.f) != null && hdVar2.c);
                int i6 = xdVar3.p0[1];
                if (i6 != 3 || zL2) {
                    if (!xdVar3.A()) {
                        if (hdVar9 == hdVar10 && hdVar11.f == null) {
                            int iE3 = hdVar10.e() + iD2;
                            xdVar3.L(iE3, xdVar3.l() + iE3);
                        } else if (hdVar9 == hdVar11 && hdVar10.f == null) {
                            int iE4 = iD2 - hdVar11.e();
                            xdVar3.L(iE4 - xdVar3.l(), iE4);
                        } else if (z2 && !xdVar3.z()) {
                            k1(i5, xdVar3, mdVar);
                        }
                        s1(i5, xdVar3, mdVar);
                    }
                } else if (i6 == 3 && xdVar3.y >= 0 && xdVar3.f59x >= 0) {
                    if (xdVar3.g0 != 8) {
                        if (xdVar3.s == 0) {
                            if (xdVar3.W == 0.0f) {
                            }
                        }
                    }
                    if (!xdVar3.z() && !xdVar3.F && z2 && !xdVar3.z()) {
                        l1(i5, xdVar, mdVar, xdVar3);
                    }
                }
            }
        }
        hd hdVarJ3 = xdVar.j(6);
        if (hdVarJ3.a != null && hdVarJ3.c) {
            int iD3 = hdVarJ3.d();
            for (hd hdVar12 : hdVarJ3.a) {
                xd xdVar4 = hdVar12.d;
                int i7 = i2 + 1;
                boolean zL3 = l(xdVar4);
                if (xdVar4.A() && zL3) {
                    yd.W(xdVar4, mdVar, new n8());
                }
                if (xdVar4.p0[1] != 3 || zL3) {
                    if (!xdVar4.A() && hdVar12 == (hdVar = xdVar4.M)) {
                        int iE5 = hdVar12.e() + iD3;
                        if (xdVar4.E) {
                            int i8 = iE5 - xdVar4.a0;
                            int i9 = xdVar4.V + i8;
                            xdVar4.Z = i8;
                            xdVar4.J.l(i8);
                            xdVar4.L.l(i9);
                            hdVar.l(iE5);
                            xdVar4.l = true;
                        }
                        s1(i7, xdVar4, mdVar);
                    }
                }
            }
        }
        xdVar.n = true;
    }

    public static int t(int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, int i7) {
        if (z != z2) {
            return z ? 1 : -1;
        }
        if (z || i2 == i5) {
            return (z || i3 == i6) ? Integer.compare(i4, i7) : Integer.compare(i3, i6);
        }
        return Integer.compare(i2, i5);
    }

    public static String t0(String str) {
        if ("accepted".equals(str)) {
            return "Accepted";
        }
        if ("rejected".equals(str)) {
            return "Rejected";
        }
        if ("missed".equals(str)) {
            return "Missed";
        }
        return "filtered".equals(str) ? "Filtered" : "";
    }

    public static LinkedHashSet t1(AccessibilityNodeInfo accessibilityNodeInfo) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (accessibilityNodeInfo == null) {
            return linkedHashSet;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(accessibilityNodeInfo);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            int i3 = i2 + 1;
            if (i2 >= 400) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.poll();
            if (accessibilityNodeInfo2.isVisibleToUser()) {
                b(linkedHashSet, accessibilityNodeInfo2.getText());
                b(linkedHashSet, accessibilityNodeInfo2.getContentDescription());
            }
            for (int i4 = 0; i4 < accessibilityNodeInfo2.getChildCount(); i4++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i4);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i2 = i3;
        }
        return linkedHashSet;
    }

    public static boolean u(float f2, float f3) {
        return f2 > 0.0f || f3 > 0.0f;
    }

    public static int u0(float f2, int i2, int i3) {
        return hc.b(hc.d(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static void u1(SharedPreferences.Editor editor, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        v1(editor, "rapido", jSONObject.optJSONObject("rapido"));
        v1(editor, "ola", jSONObject.optJSONObject("ola"));
        v1(editor, "porter", jSONObject.optJSONObject("porter"));
        v1(editor, "uber", jSONObject.optJSONObject("uber"));
    }

    public static final void v(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
    }

    public static ArrayList v0(ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList<ga> arrayList2 = new ArrayList(arrayList);
        arrayList2.sort(Comparator.comparingInt(new fa(0)).thenComparingInt(new fa(1)));
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (ga gaVar : arrayList2) {
            String str = gaVar.a;
            if (str != null && !str.trim().isEmpty() && (i3 = gaVar.d) > (i2 = gaVar.b) && (i5 = gaVar.e) > (i4 = gaVar.c)) {
                String strTrim = gaVar.a.trim();
                if (hashSet.add(strTrim + "|" + i2 + "|" + i4 + "|" + i3 + "|" + i5)) {
                    arrayList3.add(strTrim);
                }
            }
        }
        return arrayList3;
    }

    public static void v1(SharedPreferences.Editor editor, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strConcat = ".".concat(str);
        editor.putFloat(th0.q("minFare", strConcat), (float) jSONObject.optDouble("minFare", 0.0d));
        editor.putFloat("maxPickupKm" + strConcat, (float) jSONObject.optDouble("maxPickupKm", 0.0d));
        editor.putFloat("minDropKm" + strConcat, (float) jSONObject.optDouble("minDropKm", 0.0d));
        editor.putString("filterMode" + strConcat, D0(jSONObject.optString("filterMode", "distance")));
        editor.putString(th0.q("dropKeywords", strConcat), jSONObject.optString("dropKeywords", ""));
        editor.putBoolean(th0.q("includeBonusInFare", strConcat), jSONObject.optBoolean("includeBonus", true));
        editor.putBoolean(th0.q("scheduleEnabled", strConcat), jSONObject.optBoolean("scheduleEnabled", false));
        editor.putString(th0.q("scheduleStart", strConcat), E0(jSONObject.optString("scheduleStart", "06:00"), "06:00"));
        editor.putString("scheduleEnd" + strConcat, E0(jSONObject.optString("scheduleEnd", "23:00"), "23:00"));
        editor.putBoolean("rejectModeEnabled" + strConcat, jSONObject.optBoolean("rejectModeEnabled", false));
    }

    public static boolean w(int i2, CharSequence charSequence, boolean z, boolean z2) {
        if (i2 != 2 || !z || !z2 || charSequence == null) {
            return false;
        }
        String string = charSequence.toString();
        return string.contains("CardView") || string.contains("ViewGroup");
    }

    public static List w0(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        yn0.l(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static void x(int i2, int i3, zi ziVar) throws ys0 {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (!i0(ziVar.a(i5, i3))) {
                throw new ys0();
            }
            ziVar.b(i5, i3, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0270  */
    /* JADX WARN: Code duplicated, block: B:119:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0281  */
    /* JADX WARN: Code duplicated, block: B:125:0x028c A[LOOP:1: B:121:0x027f->B:125:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x028b A[SYNTHETIC] */
    public static int x0(int i2, int i3, String str) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iMin;
        int i8 = i2;
        int i9 = 3;
        int i10 = 4;
        if (i8 < str.length()) {
            int i11 = 6;
            float[] fArr = {1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            if (i3 == 0) {
                // fill-array-data instruction
                fArr[0] = 0.0f;
                fArr[1] = 1.0f;
                fArr[2] = 1.0f;
                fArr[3] = 1.0f;
                fArr[4] = 1.0f;
                fArr[5] = 1.25f;
            } else {
                fArr[i3] = 0.0f;
            }
            byte[] bArr = new byte[6];
            int[] iArr = new int[6];
            int i12 = 0;
            while (true) {
                int i13 = i8 + i12;
                i4 = 1;
                if (i13 == str.length()) {
                    Arrays.fill(bArr, (byte) 0);
                    Arrays.fill(iArr, 0);
                    int iH = H(fArr, iArr, bArr);
                    int i14 = 0;
                    for (int i15 = 0; i15 < i11; i15++) {
                        i14 += bArr[i15];
                    }
                    if (iArr[0] == iH) {
                        i5 = i9;
                        i4 = 0;
                    } else if (i14 == 1) {
                        if (bArr[5] > 0) {
                            i5 = i9;
                            i4 = 5;
                        } else if (bArr[i10] > 0) {
                            i5 = i9;
                            i4 = i10;
                        } else if (bArr[2] > 0) {
                            i5 = i9;
                            i4 = 2;
                        } else if (bArr[i9] > 0) {
                            i5 = i9;
                            i4 = i5;
                        }
                    }
                } else {
                    char cCharAt = str.charAt(i13);
                    i12++;
                    if (f0(cCharAt)) {
                        fArr[0] = fArr[0] + 0.5f;
                    } else if (l0(cCharAt)) {
                        float fCeil = (float) Math.ceil(fArr[0]);
                        fArr[0] = fCeil;
                        fArr[0] = fCeil + 2.0f;
                    } else {
                        float fCeil2 = (float) Math.ceil(fArr[0]);
                        fArr[0] = fCeil2;
                        fArr[0] = fCeil2 + 1.0f;
                    }
                    if (m0(cCharAt)) {
                        fArr[1] = fArr[1] + 0.6666667f;
                    } else if (l0(cCharAt)) {
                        fArr[1] = fArr[1] + 2.6666667f;
                    } else {
                        fArr[1] = fArr[1] + 1.3333334f;
                    }
                    if (o0(cCharAt)) {
                        fArr[2] = fArr[2] + 0.6666667f;
                    } else if (l0(cCharAt)) {
                        fArr[2] = fArr[2] + 2.6666667f;
                    } else {
                        fArr[2] = fArr[2] + 1.3333334f;
                    }
                    if (p0(cCharAt)) {
                        fArr[3] = fArr[3] + 0.6666667f;
                    } else if (l0(cCharAt)) {
                        fArr[3] = fArr[3] + 4.3333335f;
                    } else {
                        fArr[3] = fArr[3] + 3.3333333f;
                    }
                    if (n0(cCharAt)) {
                        fArr[i10] = fArr[i10] + 0.75f;
                    } else if (l0(cCharAt)) {
                        fArr[i10] = fArr[i10] + 4.25f;
                    } else {
                        fArr[i10] = fArr[i10] + 3.25f;
                    }
                    fArr[5] = fArr[5] + 1.0f;
                    if (i12 >= i10) {
                        Arrays.fill(bArr, (byte) 0);
                        Arrays.fill(iArr, 0);
                        H(fArr, iArr, bArr);
                        if (iArr[0] < Math.min(Math.min(iArr[5], Math.min(iArr[1], Math.min(iArr[2], iArr[3]))), iArr[i10])) {
                            i4 = 0;
                        } else {
                            int i16 = iArr[5];
                            if (i16 < iArr[0] || i16 + 1 < Math.min(iArr[1], Math.min(iArr[2], Math.min(iArr[3], iArr[i10])))) {
                                i4 = 5;
                            } else {
                                if (iArr[i10] + 1 < Math.min(Math.min(iArr[5], Math.min(iArr[1], Math.min(iArr[2], iArr[3]))), iArr[0])) {
                                    i4 = i10;
                                } else {
                                    if (iArr[2] + 1 < Math.min(Math.min(iArr[5], Math.min(iArr[1], Math.min(iArr[i10], iArr[3]))), iArr[0])) {
                                        i5 = 3;
                                        i4 = 2;
                                    } else {
                                        if (iArr[3] + 1 >= Math.min(Math.min(iArr[5], Math.min(iArr[1], Math.min(iArr[4], iArr[2]))), iArr[0])) {
                                            if (iArr[1] + 1 < Math.min(iArr[0], Math.min(iArr[5], Math.min(iArr[4], iArr[2])))) {
                                                int i17 = iArr[1];
                                                int i18 = iArr[3];
                                                if (i17 >= i18) {
                                                    if (i17 == i18) {
                                                        int i19 = i8 + i12 + 1;
                                                        while (true) {
                                                            if (i19 < str.length()) {
                                                                char cCharAt2 = str.charAt(i19);
                                                                if (cCharAt2 != '\r' && cCharAt2 != '*' && cCharAt2 != '>') {
                                                                    if (p0(cCharAt2)) {
                                                                        i19++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i4 = 1;
                                            }
                                            i7 = 3;
                                            i6 = 4;
                                        }
                                        i5 = 3;
                                        i4 = 3;
                                    }
                                }
                            }
                        }
                        i5 = 3;
                    } else {
                        i6 = i10;
                        i7 = 3;
                    }
                    i10 = i6;
                    i9 = i7;
                    i11 = 6;
                }
                if (i3 != i5 && i4 == i5) {
                    int iMin2 = Math.min(i8 + 3, str.length());
                    while (i8 < iMin2) {
                        if (!p0(str.charAt(i8))) {
                            return 0;
                        }
                        i8++;
                    }
                } else if (i3 == 4 && i4 == 4) {
                    iMin = Math.min(i8 + 4, str.length());
                    while (i8 < iMin) {
                        if (!n0(str.charAt(i8))) {
                            return 0;
                        }
                        i8++;
                    }
                }
                return i4;
            }
        }
        i4 = i3;
        i5 = i9;
        if (i3 != i5) {
            if (i3 == 4) {
                iMin = Math.min(i8 + 4, str.length());
                while (i8 < iMin) {
                    if (!n0(str.charAt(i8))) {
                        return 0;
                    }
                    i8++;
                }
            }
        } else if (i3 == 4) {
            iMin = Math.min(i8 + 4, str.length());
            while (i8 < iMin) {
                if (!n0(str.charAt(i8))) {
                    return 0;
                }
                i8++;
            }
        }
        return i4;
    }

    public static void y(int i2, int i3, zi ziVar) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = h[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                ziVar.b(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static boolean y0(CharSequence charSequence, String[] strArr, boolean z) {
        if (z && charSequence != null && strArr != null && zm0.a(charSequence)) {
            String strA = ak.a(r(charSequence));
            if (!strA.isEmpty() && strA.length() <= 80) {
                for (String str : strArr) {
                    if (zm0.a(str)) {
                        String strA2 = ak.a(r(str));
                        if (strA2.isEmpty()) {
                            continue;
                        } else {
                            int iIndexOf = strA.indexOf(strA2);
                            int length = strA2.length() + iIndexOf;
                            if (iIndexOf >= 0 && ((iIndexOf <= 0 || !Character.isLetterOrDigit(strA.charAt(iIndexOf - 1))) && (length >= strA.length() || !Character.isLetterOrDigit(strA.charAt(length))))) {
                                String strTrim = (strA.substring(0, iIndexOf) + " " + strA.substring(length)).replaceAll("[^\\p{L}\\p{N}]+", " ").trim();
                                if (strTrim.isEmpty()) {
                                    return true;
                                }
                                for (String str2 : strTrim.split(" +")) {
                                    if (str2.equals("tap") || str2.equals("to") || str2.equals("now") || str2.equals("ride") || str2.equals("trip") || str2.equals("request") || str2.equals("button") || str2.equals("activate")) {
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void z(int i2, int i3, zi ziVar) throws ys0 {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (!i0(ziVar.a(i2, i5))) {
                throw new ys0();
            }
            ziVar.b(i2, i5, 0);
        }
    }

    public static boolean z0(int i2) {
        return i2 == 16 || i2 == 2048 || i2 == 32 || i2 == 4096 || i2 == 4194304;
    }

    public abstract void H0(int i2);

    public abstract void I0(Typeface typeface, boolean z);

    public float T(View view) {
        if (s) {
            try {
                return mq0.a(view);
            } catch (NoSuchMethodError unused) {
                s = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void T0(r rVar, r rVar2);

    public abstract void U0(r rVar, Thread thread);

    public void g1(View view, float f2) {
        if (s) {
            try {
                mq0.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                s = false;
            }
        }
        view.setAlpha(f2);
    }

    public void h1(View view, int i2) {
        if (!u) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                t = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            u = true;
        }
        Field field = t;
        if (field != null) {
            try {
                t.setInt(view, i2 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract boolean n(s sVar, o oVar);

    public abstract boolean o(s sVar, Object obj, Object obj2);

    public abstract boolean p(s sVar, r rVar, r rVar2);
}
