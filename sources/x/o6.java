package x;

import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {
    public static volatile String a = null;
    public static volatile String b = null;
    public static volatile String c = null;
    public static final j9 d = new j9();
    public static final String[] e = {"standard", "accelerate", "decelerate", "linear"};
    public static final int[][] f = {new int[]{120256, 125680, 128380, 120032, 125560, 128318, 108736, 119920, 108640, 86080, 108592, 86048, 110016, 120560, 125820, 109792, 120440, 125758, 88256, 109680, 88160, 89536, 110320, 120700, 89312, 110200, 120638, 89200, 110140, 89840, 110460, 89720, 110398, 89980, 128506, 119520, 125304, 128190, 107712, 119408, 125244, 107616, 119352, 84032, 107568, 119324, 84000, 107544, 83984, 108256, 119672, 125374, 85184, 108144, 119612, 85088, 108088, 119582, 85040, 108060, 85728, 108408, 119742, 85616, 108348, 85560, 108318, 85880, 108478, 85820, 85790, 107200, 119152, 125116, 107104, 119096, 125086, 83008, 107056, 119068, 82976, 107032, 82960, 82952, 83648, 107376, 119228, 83552, 107320, 119198, 83504, 107292, 83480, 83468, 83824, 107452, 83768, 107422, 83740, 83900, 106848, 118968, 125022, 82496, 106800, 118940, 82464, 106776, 118926, 82448, 106764, 82440, 106758, 82784, 106936, 119006, 82736, 106908, 82712, 106894, 82700, 82694, 106974, 82830, 82240, 106672, 118876, 82208, 106648, 118862, 82192, 106636, 82184, 106630, 82180, 82352, 82328, 82316, 82080, 118830, 106572, 106566, 82050, 117472, 124280, 127678, 103616, 117360, 124220, 103520, 117304, 124190, 75840, 103472, 75808, 104160, 117624, 124350, 76992, 104048, 117564, 76896, 103992, 76848, 76824, 77536, 104312, 117694, 77424, 104252, 77368, 77340, 77688, 104382, 77628, 77758, 121536, 126320, 128700, 121440, 126264, 128670, 111680, 121392, 126236, 111648, 121368, 126222, 111632, 121356, 103104, 117104, 124092, 112320, 103008, 117048, 124062, 112224, 121656, 126366, 93248, 74784, 102936, 117006, 93216, 112152, 93200, 75456, 103280, 117180, 93888, 75360, 103224, 117150, 93792, 112440, 121758, 93744, 75288, 93720, 75632, 103356, 94064, 75576, 103326, 94008, 112542, 93980, 75708, 94140, 75678, 94110, 121184, 126136, 128606, 111168, 121136, 126108, 111136, 121112, 126094, 111120, 121100, 111112, 111108, 102752, 116920, 123998, 111456, 102704, 116892, 91712, 74272, 121244, 116878, 91680, 74256, 102668, 91664, 111372, 102662, 74244, 74592, 102840, 116958, 92000, 74544, 102812, 91952, 111516, 102798, 91928, 74508, 74502, 74680, 102878, 92088, 74652, 92060, 74638, 92046, 92126, 110912, 121008, 126044, 110880, 120984, 126030, 110864, 120972, 110856, 120966, 110852, 110850, 74048, 102576, 116828, 90944, 74016, 102552, 116814, 90912, 111000, 121038, 90896, 73992, 102534, 90888, 110982, 90884, 74160, 102620, 91056, 74136, 102606, 91032, 111054, 91020, 74118, 91014, 91100, 91086, 110752, 120920, 125998, 110736, 120908, 110728, 120902, 110724, 110722, 73888, 102488, 116782, 90528, 73872, 102476, 90512, 110796, 102470, 90504, 73860, 90500, 73858, 73944, 90584, 90572, 90566, 120876, 120870, 110658, 102444, 73800, 90312, 90308, 90306, 101056, 116080, 123580, 100960, 116024, 70720, 100912, 115996, 70688, 100888, 70672, 70664, 71360, 101232, 116156, 71264, 101176, 116126, 71216, 101148, 71192, 71180, 71536, 101308, 71480, 101278, 71452, 71612, 71582, 118112, 124600, 127838, 105024, 118064, 124572, 104992, 118040, 124558, 104976, 118028, 104968, 118022, 100704, 115896, 123486, 105312, 100656, 115868, 79424, 70176, 118172, 115854, 79392, 105240, 100620, 79376, 70152, 79368, 70496, 100792, 115934, 79712, 70448, 118238, 79664, 105372, 100750, 79640, 70412, 79628, 70584, 100830, 79800, 70556, 79772, 70542, 70622, 79838, 122176, 126640, 128860, 122144, 126616, 128846, 122128, 126604, 122120, 126598, 122116, 104768, 117936, 124508, 113472, 104736, 126684, 124494, 113440, 122264, 126670, 113424, 104712, 117894, 113416, 122246, 104706, 69952, 100528, 115804, 78656, 69920, 100504, 115790, 96064, 78624, 104856, 117966, 96032, 113560, 122318, 100486, 96016, 78600, 104838, 96008, 69890, 70064, 100572, 78768, 70040, 100558, 96176, 78744, 104910, 96152, 113614, 70022, 78726, 70108, 78812, 70094, 96220, 78798, 122016, 126552, 128814, 122000, 126540, 121992, 126534, 121988, 121986, 104608, 117848, 124462, 113056, 104592, 126574, 113040, 122060, 117830, 113032, 104580, 113028, 104578, 113026, 69792, 100440, 115758, 78240, 69776, 100428, 95136, 78224, 104652, 100422, 95120, 113100, 69764, 95112, 78212, 69762, 78210, 69848, 100462, 78296, 69836, 95192, 78284, 69830, 95180, 78278, 69870, 95214, 121936, 126508, 121928, 126502, 121924, 121922, 104528, 117804, 112848, 104520, 117798, 112840, 121958, 112836, 104514, 112834, 69712, 100396, 78032, 69704, 100390, 94672, 78024, 104550, 94664, 112870, 69698, 94660, 78018, 94658, 78060, 94700, 94694, 126486, 121890, 117782, 104484, 104482, 69672, 77928, 94440, 69666, 77922, 99680, 68160, 99632, 68128, 99608, 115342, 68112, 99596, 68104, 99590, 68448, 99768, 115422, 68400, 99740, 68376, 99726, 68364, 68358, 68536, 99806, 68508, 68494, 68574, 101696, 116400, 123740, 101664, 116376, 101648, 116364, 101640, 116358, 101636, 67904, 99504, 115292, 72512, 67872, 116444, 115278, 72480, 101784, 116430, 72464, 67848, 99462, 72456, 101766, 67842, 68016, 99548, 72624, 67992, 99534, 72600, 101838, 72588, 67974, 68060, 72668, 68046, 72654, 118432, 124760, 127918, 118416, 124748, 118408, 124742, 118404, 118402, 101536, 116312, 105888, 101520, 116300, 105872, 118476, 116294, 105864, 101508, 105860, 101506, 105858, 67744, 99416, 72096, 67728, 116334, 80800, 72080, 101580, 99398, 80784, 105932, 67716, 80776, 72068, 67714, 72066, 67800, 99438, 72152, 67788, 80856, 72140, 67782, 80844, 72134, 67822, 72174, 80878, 126800, 128940, 126792, 128934, 126788, 126786, 118352, 124716, 122576, 126828, 124710, 122568, 126822, 122564, 118338, 122562, 101456, 116268, 105680, 101448, 116262, 114128, 105672, 118374, 114120, 122598, 101442, 114116, 105666, 114114, 67664, 99372, 71888, 67656, 99366, 80336, 71880, 101478, 97232, 80328, 105702, 67650, 97224, 114150, 71874, 97220, 67692, 71916, 67686, 80364, 71910, 97260, 80358, 97254, 126760, 128918, 126756, 126754, 118312, 124694, 122472, 126774, 122468, 118306, 122466, 101416, 116246, 105576, 101412, 113896, 105572, 101410, 113892, 105570, 113890, 67624, 99350, 71784, 101430, 80104, 71780, 67618, 96744, 80100, 71778, 96740, 80098, 96738, 71798, 96758, 126738, 122420, 122418, 105524, 113780, 113778, 71732, 79988, 96500, 96498, 66880, 66848, 98968, 66832, 66824, 66820, 66992, 66968, 66956, 66950, 67036, 67022, 100000, 99984, 115532, 99976, 115526, 99972, 99970, 66720, 98904, 69024, 100056, 98892, 69008, 100044, 69000, 100038, 68996, 66690, 68994, 66776, 98926, 69080, 100078, 69068, 66758, 69062, 66798, 69102, 116560, 116552, 116548, 116546, 99920, 102096, 116588, 115494, 102088, 116582, 102084, 99906, 102082, 66640, 68816, 66632, 98854, 73168, 68808, 66628, 73160, 68804, 66626, 73156, 68802, 66668, 68844, 66662, 73196, 68838, 73190, 124840, 124836, 124834, 116520, 118632, 124854, 118628, 116514, 118626, 99880, 115478, 101992, 116534, 106216, 101988, 99874, 106212, 101986, 106210, 66600, 98838, 68712, 99894, 72936, 68708, 66594, 81384, 72932, 68706, 81380, 72930, 66614, 68726, 72950, 81398, 128980, 128978, 124820, 126900, 124818, 126898, 116500, 118580, 116498, 122740, 118578, 122738, 99860, 101940, 99858, 106100, 101938, 114420}, new int[]{128352, 129720, 125504, 128304, 129692, 125472, 128280, 129678, 125456, 128268, 125448, 128262, 125444, 125792, 128440, 129758, 120384, 125744, 128412, 120352, 125720, 128398, 120336, 125708, 120328, 125702, 120324, 120672, 125880, 128478, 110144, 120624, 125852, 110112, 120600, 125838, 110096, 120588, 110088, 120582, 110084, 110432, 120760, 125918, 89664, 110384, 120732, 89632, 110360, 120718, 89616, 110348, 89608, 110342, 89952, 110520, 120798, 89904, 110492, 89880, 110478, 89868, 90040, 110558, 90012, 89998, 125248, 128176, 129628, 125216, 128152, 129614, 125200, 128140, 125192, 128134, 125188, 125186, 119616, 125360, 128220, 119584, 125336, 128206, 119568, 125324, 119560, 125318, 119556, 119554, 108352, 119728, 125404, 108320, 119704, 125390, 108304, 119692, 108296, 119686, 108292, 108290, 85824, 108464, 119772, 85792, 108440, 119758, 85776, 108428, 85768, 108422, 85764, 85936, 108508, 85912, 108494, 85900, 85894, 85980, 85966, 125088, 128088, 129582, 125072, 128076, 125064, 128070, 125060, 125058, 119200, 125144, 128110, 119184, 125132, 119176, 125126, 119172, 119170, 107424, 119256, 125166, 107408, 119244, 107400, 119238, 107396, 107394, 83872, 107480, 119278, 83856, 107468, 83848, 107462, 83844, 83842, 83928, 107502, 83916, 83910, 83950, 125008, 128044, 125000, 128038, 124996, 124994, 118992, 125036, 118984, 125030, 118980, 118978, 106960, 119020, 106952, 119014, 106948, 106946, 82896, 106988, 82888, 106982, 82884, 82882, 82924, 82918, 124968, 128022, 124964, 124962, 118888, 124982, 118884, 118882, 106728, 118902, 106724, 106722, 82408, 106742, 82404, 82402, 124948, 124946, 118836, 118834, 106612, 106610, 124224, 127664, 129372, 124192, 127640, 129358, 124176, 127628, 124168, 127622, 124164, 124162, 117568, 124336, 127708, 117536, 124312, 127694, 117520, 124300, 117512, 124294, 117508, 117506, 104256, 117680, 124380, 104224, 117656, 124366, 104208, 117644, 104200, 117638, 104196, 104194, 77632, 104368, 117724, 77600, 104344, 117710, 77584, 104332, 77576, 104326, 77572, 77744, 104412, 77720, 104398, 77708, 77702, 77788, 77774, 128672, 129880, 93168, 128656, 129868, 92664, 128648, 129862, 92412, 128644, 128642, 124064, 127576, 129326, 126368, 124048, 129902, 126352, 128716, 127558, 126344, 124036, 126340, 124034, 126338, 117152, 124120, 127598, 121760, 117136, 124108, 121744, 126412, 124102, 121736, 117124, 121732, 117122, 121730, 103328, 117208, 124142, 112544, 103312, 117196, 112528, 121804, 117190, 112520, 103300, 112516, 103298, 112514, 75680, 103384, 117230, 94112, 75664, 103372, 94096, 112588, 103366, 94088, 75652, 94084, 75650, 75736, 103406, 94168, 75724, 94156, 75718, 94150, 75758, 128592, 129836, 91640, 128584, 129830, 91388, 128580, 91262, 128578, 123984, 127532, 126160, 123976, 127526, 126152, 128614, 126148, 123970, 126146, 116944, 124012, 121296, 116936, 124006, 121288, 126182, 121284, 116930, 121282, 102864, 116972, 111568, 102856, 116966, 111560, 121318, 111556, 102850, 111554, 74704, 102892, 92112, 74696, 102886, 92104, 111590, 92100, 74690, 92098, 74732, 92140, 74726, 92134, 128552, 129814, 90876, 128548, 90750, 128546, 123944, 127510, 126056, 128566, 126052, 123938, 126050, 116840, 123958, 121064, 116836, 121060, 116834, 121058, 102632, 116854, 111080, 121078, 111076, 102626, 111074, 74216, 102646, 91112, 74212, 91108, 74210, 91106, 74230, 91126, 128532, 90494, 128530, 123924, 126004, 123922, 126002, 116788, 120948, 116786, 120946, 102516, 110836, 102514, 110834, 73972, 90612, 73970, 90610, 128522, 123914, 125978, 116762, 120890, 102458, 110714, 123552, 127320, 129198, 123536, 127308, 123528, 127302, 123524, 123522, 116128, 123608, 127342, 116112, 123596, 116104, 123590, 116100, 116098, 101280, 116184, 123630, 101264, 116172, 101256, 116166, 101252, 101250, 71584, 101336, 116206, 71568, 101324, 71560, 101318, 71556, 71554, 71640, 101358, 71628, 71622, 71662, 127824, 129452, 79352, 127816, 129446, 79100, 127812, 78974, 127810, 123472, 127276, 124624, 123464, 127270, 124616, 127846, 124612, 123458, 124610, 115920, 123500, 118224, 115912, 123494, 118216, 124646, 118212, 115906, 118210, 100816, 115948, 105424, 100808, 115942, 105416, 118246, 105412, 100802, 105410, 70608, 100844, 79824, 70600, 100838, 79816, 105446, 79812, 70594, 79810, 70636, 79852, 70630, 79846, 129960, 95728, 113404, 129956, 95480, 113278, 129954, 95356, 95294, 127784, 129430, 78588, 128872, 129974, 95996, 78462, 128868, 127778, 95870, 128866, 123432, 127254, 124520, 123428, 126696, 128886, 123426, 126692, 124514, 126690, 115816, 123446, 117992, 115812, 122344, 117988, 115810, 122340, 117986, 122338, 100584, 115830, 104936, 100580, 113640, 104932, 100578, 113636, 104930, 113634, 70120, 100598, 78824, 70116, 96232, 78820, 70114, 96228, 78818, 96226, 70134, 78838, 129940, 94968, 113022, 129938, 94844, 94782, 127764, 78206, 128820, 127762, 95102, 128818, 123412, 124468, 123410, 126580, 124466, 126578, 115764, 117876, 115762, 122100, 117874, 122098, 100468, 104692, 100466, 113140, 104690, 113138, 69876, 78324, 69874, 95220, 78322, 95218, 129930, 94588, 94526, 127754, 128794, 123402, 124442, 126522, 115738, 117818, 121978, 100410, 104570, 112890, 69754, 78074, 94714, 94398, 123216, 127148, 123208, 127142, 123204, 123202, 115408, 123244, 115400, 123238, 115396, 115394, 99792, 115436, 99784, 115430, 99780, 99778, 68560, 99820, 68552, 99814, 68548, 68546, 68588, 68582, 127400, 129238, 72444, 127396, 72318, 127394, 123176, 127126, 123752, 123172, 123748, 123170, 123746, 115304, 123190, 116456, 115300, 116452, 115298, 116450, 99560, 115318, 101864, 99556, 101860, 99554, 101858, 68072, 99574, 72680, 68068, 72676, 68066, 72674, 68086, 72694, 129492, 80632, 105854, 129490, 80508, 80446, 127380, 72062, 127924, 127378, 80766, 127922, 123156, 123700, 123154, 124788, 123698, 124786, 115252, 116340, 115250, 118516, 116338, 118514, 99444, 101620, 99442, 105972, 101618, 105970, 67828, 72180, 67826, 80884, 72178, 80882, 97008, 114044, 96888, 113982, 96828, 96798, 129482, 80252, 130010, 97148, 80190, 97086, 127370, 127898, 128954, 123146, 123674, 124730, 126842, 115226, 116282, 118394, 122618, 99386, 101498, 105722, 114170, 67706, 71930, 80378, 96632, 113854, 96572, 96542, 80062, 96702, 96444, 96414, 96350, 123048, 123044, 123042, 115048, 123062, 115044, 115042, 99048, 115062, 99044, 99042, 67048, 99062, 67044, 67042, 67062, 127188, 68990, 127186, 123028, 123316, 123026, 123314, 114996, 115572, 114994, 115570, 98932, 100084, 98930, 100082, 66804, 69108, 66802, 69106, 129258, 73084, 73022, 127178, 127450, 123018, 123290, 123834, 114970, 115514, 116602, 98874, 99962, 102138, 66682, 68858, 73210, 81272, 106174, 81212, 81182, 72894, 81342, 97648, 114364, 97592, 114334, 97564, 97550, 81084, 97724, 81054, 97694, 97464, 114270, 97436, 97422, 80990, 97502, 97372, 97358, 97326, 114868, 114866, 98676, 98674, 66292, 66290, 123098, 114842, 115130, 98618, 99194, 66170, 67322, 69310, 73404, 73374, 81592, 106334, 81564, 81550, 73310, 81630, 97968, 114524, 97944, 114510, 97932, 97926, 81500, 98012, 81486, 97998, 97880, 114478, 97868, 97862, 81454, 97902, 97836, 97830, 69470, 73564, 73550, 81752, 106414, 81740, 81734, 73518, 81774, 81708, 81702}, new int[]{109536, 120312, 86976, 109040, 120060, 86496, 108792, 119934, 86256, 108668, 86136, 129744, 89056, 110072, 129736, 88560, 109820, 129732, 88312, 109694, 129730, 88188, 128464, 129772, 89592, 128456, 129766, 89340, 128452, 89214, 128450, 125904, 128492, 125896, 128486, 125892, 125890, 120784, 125932, 120776, 125926, 120772, 120770, 110544, 120812, 110536, 120806, 110532, 84928, 108016, 119548, 84448, 107768, 119422, 84208, 107644, 84088, 107582, 84028, 129640, 85488, 108284, 129636, 85240, 108158, 129634, 85116, 85054, 128232, 129654, 85756, 128228, 85630, 128226, 125416, 128246, 125412, 125410, 119784, 125430, 119780, 119778, 108520, 119798, 108516, 108514, 83424, 107256, 119166, 83184, 107132, 83064, 107070, 83004, 82974, 129588, 83704, 107390, 129586, 83580, 83518, 128116, 83838, 128114, 125172, 125170, 119284, 119282, 107508, 107506, 82672, 106876, 82552, 106814, 82492, 82462, 129562, 82812, 82750, 128058, 125050, 119034, 82296, 106686, 82236, 82206, 82366, 82108, 82078, 76736, 103920, 117500, 76256, 103672, 117374, 76016, 103548, 75896, 103486, 75836, 129384, 77296, 104188, 129380, 77048, 104062, 129378, 76924, 76862, 127720, 129398, 77564, 127716, 77438, 127714, 124392, 127734, 124388, 124386, 117736, 124406, 117732, 117730, 104424, 117750, 104420, 104418, 112096, 121592, 126334, 92608, 111856, 121468, 92384, 111736, 121406, 92272, 111676, 92216, 111646, 92188, 75232, 103160, 117118, 93664, 74992, 103036, 93424, 112252, 102974, 93304, 74812, 93244, 74782, 93214, 129332, 75512, 103294, 129908, 129330, 93944, 75388, 129906, 93820, 75326, 93758, 127604, 75646, 128756, 127602, 94078, 128754, 124148, 126452, 124146, 126450, 117236, 121844, 117234, 121842, 103412, 103410, 91584, 111344, 121212, 91360, 111224, 121150, 91248, 111164, 91192, 111134, 91164, 91150, 74480, 102780, 91888, 74360, 102718, 91768, 111422, 91708, 74270, 91678, 129306, 74620, 129850, 92028, 74558, 91966, 127546, 128634, 124026, 126202, 116986, 121338, 102906, 90848, 110968, 121022, 90736, 110908, 90680, 110878, 90652, 90638, 74104, 102590, 91000, 74044, 90940, 74014, 90910, 74174, 91070, 90480, 110780, 90424, 110750, 90396, 90382, 73916, 90556, 73886, 90526, 90296, 110686, 90268, 90254, 73822, 90334, 90204, 90190, 71136, 101112, 116094, 70896, 100988, 70776, 100926, 70716, 70686, 129204, 71416, 101246, 129202, 71292, 71230, 127348, 71550, 127346, 123636, 123634, 116212, 116210, 101364, 101362, 79296, 105200, 118140, 79072, 105080, 118078, 78960, 105020, 78904, 104990, 78876, 78862, 70384, 100732, 79600, 70264, 100670, 79480, 105278, 79420, 70174, 79390, 129178, 70524, 129466, 79740, 70462, 79678, 127290, 127866, 123514, 124666, 115962, 118266, 100858, 113376, 122232, 126654, 95424, 113264, 122172, 95328, 113208, 122142, 95280, 113180, 95256, 113166, 95244, 78560, 104824, 117950, 95968, 78448, 104764, 95856, 113468, 104734, 95800, 78364, 95772, 78350, 95758, 70008, 100542, 78712, 69948, 96120, 78652, 69918, 96060, 78622, 96030, 70078, 78782, 96190, 94912, 113008, 122044, 94816, 112952, 122014, 94768, 112924, 94744, 112910, 94732, 94726, 78192, 104636, 95088, 78136, 104606, 95032, 113054, 95004, 78094, 94990, 69820, 78268, 69790, 95164, 78238, 95134, 94560, 112824, 121950, 94512, 112796, 94488, 112782, 94476, 94470, 78008, 104542, 94648, 77980, 94620, 77966, 94606, 69726, 78046, 94686, 94384, 112732, 94360, 112718, 94348, 94342, 77916, 94428, 77902, 94414, 94296, 112686, 94284, 94278, 77870, 94318, 94252, 94246, 68336, 99708, 68216, 99646, 68156, 68126, 68476, 68414, 127162, 123258, 115450, 99834, 72416, 101752, 116414, 72304, 101692, 72248, 101662, 72220, 72206, 67960, 99518, 72568, 67900, 72508, 67870, 72478, 68030, 72638, 80576, 105840, 118460, 80480, 105784, 118430, 80432, 105756, 80408, 105742, 80396, 80390, 72048, 101564, 80752, 71992, 101534, 80696, 71964, 80668, 71950, 80654, 67772, 72124, 67742, 80828, 72094, 80798, 114016, 122552, 126814, 96832, 113968, 122524, 96800, 113944, 122510, 96784, 113932, 96776, 113926, 96772, 80224, 105656, 118366, 97120, 80176, 105628, 97072, 114076, 105614, 97048, 80140, 97036, 80134, 97030, 71864, 101470, 80312, 71836, 97208, 80284, 71822, 97180, 80270, 97166, 67678, 71902, 80350, 97246, 96576, 113840, 122460, 96544, 113816, 122446, 96528, 113804, 96520, 113798, 96516, 96514, 80048, 105564, 96688, 80024, 105550, 96664, 113870, 96652, 80006, 96646, 71772, 80092, 71758, 96732, 80078, 96718, 96416, 113752, 122414, 96400, 113740, 96392, 113734, 96388, 96386, 79960, 105518, 96472, 79948, 96460, 79942, 96454, 71726, 79982, 96494, 96336, 113708, 96328, 113702, 96324, 96322, 79916, 96364, 79910, 96358, 96296, 113686, 96292, 96290, 79894, 96310, 66936, 99006, 66876, 66846, 67006, 68976, 100028, 68920, 99998, 68892, 68878, 66748, 69052, 66718, 69022, 73056, 102072, 116574, 73008, 102044, 72984, 102030, 72972, 72966, 68792, 99934, 73144, 68764, 73116, 68750, 73102, 66654, 68830, 73182, 81216, 106160, 118620, 81184, 106136, 118606, 81168, 106124, 81160, 106118, 81156, 81154, 72880, 101980, 81328, 72856, 101966, 81304, 106190, 81292, 72838, 81286, 68700, 72924, 68686, 81372, 72910, 81358, 114336, 122712, 126894, 114320, 122700, 114312, 122694, 114308, 114306, 81056, 106072, 118574, 97696, 81040, 106060, 97680, 114380, 106054, 97672, 81028, 97668, 81026, 97666, 72792, 101934, 81112, 72780, 97752, 81100, 72774, 97740, 81094, 97734, 68654, 72814, 81134, 97774, 114256, 122668, 114248, 122662, 114244, 114242, 80976, 106028, 97488, 80968, 106022, 97480, 114278, 97476, 80962, 97474, 72748, 81004, 72742, 97516, 80998, 97510, 114216, 122646, 114212, 114210, 80936, 106006, 97384, 80932, 97380, 80930, 97378, 72726, 80950, 97398, 114196, 114194, 80916, 97332, 80914, 97330, 66236, 66206, 67256, 99166, 67228, 67214, 66142, 67294, 69296, 100188, 69272, 100174, 69260, 69254, 67164, 69340, 67150, 69326, 73376, 102232, 116654, 73360, 102220, 73352, 102214, 73348, 73346, 69208, 100142, 73432, 102254, 73420, 69190, 73414, 67118, 69230, 73454, 106320, 118700, 106312, 118694, 106308, 106306, 73296, 102188, 81616, 106348, 102182, 81608, 73284, 81604, 73282, 81602, 69164, 73324, 69158, 81644, 73318, 81638, 122792, 126934, 122788, 122786, 106280, 118678, 114536, 106276, 114532, 106274, 114530, 73256, 102166, 81512, 73252, 98024, 81508, 73250, 98020, 81506, 98018, 69142, 73270, 81526, 98038, 122772, 122770, 106260, 114484, 106258, 114482, 73236, 81460, 73234, 97908, 81458, 97906, 122762, 106250, 114458, 73226, 81434, 97850, 66396, 66382, 67416, 99246, 67404, 67398, 66350, 67438, 69456, 100268, 69448, 100262, 69444, 69442, 67372, 69484, 67366, 69478, 102312, 116694, 102308, 102306, 69416, 100246, 73576, 102326, 73572, 69410, 73570, 67350, 69430, 73590, 118740, 118738, 102292, 106420, 102290, 106418, 69396, 73524, 69394, 81780, 73522, 81778, 118730, 102282, 106394, 69386, 73498, 81722, 66476, 66470, 67496, 99286, 67492, 67490, 66454, 67510, 100308, 100306, 67476, 69556, 67474, 69554, 116714}};
    public static final li g = new li(25);
    public static final re h = new re(3);
    public static boolean i = false;
    public static Method j = null;
    public static boolean k = false;
    public static Field l;

    public static e80 A(le0 le0Var, int i2) {
        AccessibilityNodeInfo child;
        e80 e80Var = new e80();
        try {
            AccessibilityNodeInfo accessibilityNodeInfo = le0Var.b;
            int iMin = Math.min(Math.max(0, accessibilityNodeInfo.getChildCount()), Math.max(0, i2));
            for (int i3 = 0; i3 < iMin; i3++) {
                AccessibilityNodeInfo child2 = null;
                try {
                    child = (!le0Var.a || Build.VERSION.SDK_INT < 33) ? accessibilityNodeInfo.getChild(i3) : accessibilityNodeInfo.getChild(i3, 0);
                } catch (RuntimeException unused) {
                    child = null;
                }
                if (child == null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 33 && !le0Var.a) {
                            child2 = accessibilityNodeInfo.getChild(i3, 0);
                        }
                        child = child2;
                    } catch (RuntimeException unused2) {
                    }
                }
                if (child == null) {
                    e80Var.f = true;
                } else {
                    ((List) e80Var.g).add(child);
                }
            }
            return e80Var;
        } catch (RuntimeException unused3) {
            e80Var.f = true;
            return e80Var;
        }
    }

    public static String B(Context context) {
        String str = c;
        if (str != null) {
            return str;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        c = string == null ? "" : string.trim();
        return c;
    }

    public static boolean C(ContextWrapper contextWrapper, SharedPreferences sharedPreferences) {
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnectionA = bg0.a(contextWrapper, new URL("https://api.fastclicker.online/api/fc/settings"));
            httpURLConnectionA.setConnectTimeout(8000);
            httpURLConnectionA.setReadTimeout(8000);
            httpURLConnectionA.setRequestMethod("GET");
            if (httpURLConnectionA.getResponseCode() != 200) {
                httpURLConnectionA.disconnect();
                return false;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream inputStream = httpURLConnectionA.getInputStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        inputStream.close();
                        JSONObject jSONObjectOptJSONObject = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("appUpdate");
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("latestVersionCode")) {
                            c(sharedPreferences, jSONObjectOptJSONObject);
                            httpURLConnectionA.disconnect();
                            return true;
                        }
                        httpURLConnectionA.disconnect();
                        return false;
                    }
                    if (byteArrayOutputStream.size() + i2 > 1048576) {
                        inputStream.close();
                        httpURLConnectionA.disconnect();
                        return false;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception unused) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            return false;
        } catch (Throwable th3) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th3;
        }
    }

    public static boolean D(long j2, boolean z, boolean z2) {
        return j2 >= 0 && (!z ? j2 > 64 : !z2 || j2 > 12);
    }

    public static boolean E(SharedPreferences sharedPreferences) {
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("mandatoryUpdateConfig", "{}"));
            return jSONObject.optBoolean("forceUpdate", false) && jSONObject.optInt("latestVersionCode", 0) > 116;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String F(String str, boolean z, String str2, String str3, String str4) {
        if (z && "combo".equals(str2) && vt.F(str2, str3, str)) {
            if (vt.F(str2, str3, str4)) {
                return str4;
            }
            String[] strArr = {"rapido", "ola", "porter", "uber"};
            for (int i2 = 0; i2 < 4; i2++) {
                String str5 = strArr[i2];
                if (vt.F(str2, str3, str5)) {
                    return str5;
                }
            }
        }
        return str;
    }

    public static boolean G(on0 on0Var, on0 on0Var2) {
        return on0Var.a == on0Var2.a && on0Var.b == on0Var2.b && on0Var.c == on0Var2.c && on0Var.d == on0Var2.d;
    }

    public static HashMap H(Map map, String str, String... strArr) {
        HashMap map2 = new HashMap();
        String[] strArr2 = {"comboSharedFilters", "comboFilterEditCategory", "planCategory", "planPlatforms"};
        for (int i2 = 0; i2 < 4; i2++) {
            String str2 = strArr2[i2];
            if (map.containsKey(str2)) {
                map2.put(str2, map.get(str2));
            }
        }
        for (String str3 : strArr) {
            String[] strArr3 = {str3, str3 + "." + str};
            for (int i3 = 0; i3 < 2; i3++) {
                String str4 = strArr3[i3];
                if (map.containsKey(str4)) {
                    map2.put(str4, map.get(str4));
                }
            }
        }
        return map2;
    }

    public static String I(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                sb.append(String.format(Locale.US, "%02X", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static AlertDialog J(Activity activity, JSONObject jSONObject, boolean z, sv svVar) {
        if (jSONObject == null || activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        float f2 = activity.getResources().getDisplayMetrics().density;
        int iRound = Math.round(20.0f * f2);
        linearLayout.setPadding(iRound, iRound, iRound, iRound);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-15526615, -14475703, -13360027});
        gradientDrawable.setCornerRadius(26.0f * f2);
        gradientDrawable.setStroke(Math.max(1, Math.round(f2)), -7637428);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(activity.getApplicationInfo().loadIcon(activity.getPackageManager()));
        imageView.setContentDescription("FastClicker");
        float f3 = 56.0f * f2;
        linearLayout2.addView(imageView, new LinearLayout.LayoutParams(Math.round(f3), Math.round(f3)));
        TextView textView = new TextView(activity);
        textView.setText("PREMIUM UPDATE");
        textView.setTextSize(11.0f);
        textView.setTextColor(-1652342);
        Typeface typeface = Typeface.DEFAULT;
        textView.setTypeface(typeface, 1);
        textView.setLetterSpacing(0.14f);
        int i2 = iRound / 2;
        textView.setPadding(0, iRound, 0, i2);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(activity);
        StringBuilder sb = new StringBuilder("FastClicker ");
        sb.append(jSONObject.optString("latestVersionName", ""));
        sb.append(z ? "\nUpdate required" : "\nUpdate available");
        textView2.setText(sb.toString());
        textView2.setTextSize(24.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(typeface, 1);
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(activity);
        textView3.setText(jSONObject.optString("message", "Install the latest FastClicker to continue."));
        textView3.setTextSize(16.0f);
        textView3.setTextColor(-1579777);
        textView3.setLineSpacing(f2 * 4.0f, 1.08f);
        textView3.setPadding(0, iRound, 0, iRound);
        linearLayout2.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
        TextView textView4 = new TextView(activity);
        textView4.setText((z ? "Auto-accept is paused until you update.\n" : "").concat("Your plan and remaining days are unchanged."));
        textView4.setTextSize(13.0f);
        textView4.setTextColor(-3817761);
        textView4.setPadding(0, 0, 0, iRound);
        linearLayout2.addView(textView4);
        final ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.setScrollbarFadingEnabled(false);
        scrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        final TextView textView5 = new TextView(activity);
        textView5.setText("Swipe up to read more  •  नीचे अपडेट करें");
        textView5.setTextColor(-4213543);
        textView5.setTextSize(11.0f);
        textView5.setGravity(17);
        textView5.setPadding(0, i2, 0, i2);
        linearLayout.addView(textView5);
        Button button = new Button(activity);
        String strOptString = jSONObject.optString("buttonText", "");
        String strReplaceAll = strOptString == null ? "" : strOptString.trim().replaceAll("\\s+", " ");
        if (strReplaceAll.isEmpty() || strReplaceAll.length() > 60) {
            strReplaceAll = "UPDATE NOW  ↓";
        }
        button.setText(strReplaceAll);
        button.setAllCaps(false);
        button.setTextSize(16.0f);
        button.setSingleLine(false);
        button.setHorizontallyScrolling(false);
        button.setTypeface(typeface, 1);
        button.setTextColor(-14608082);
        button.setMinHeight(Math.round(f3));
        button.setPadding(i2, i2, i2, i2);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-796260, -2707093});
        float f4 = 14.0f * f2;
        gradientDrawable2.setCornerRadius(f4);
        button.setBackgroundTintList(null);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(857807150), gradientDrawable2, null));
        linearLayout.addView(button, new LinearLayout.LayoutParams(-1, -2));
        scrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: x.ww
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                textView5.setVisibility(scrollView.canScrollVertically(1) ? 0 : 8);
            }
        });
        button.setOnClickListener(new n7(svVar, jSONObject.optString("apkUrl", ""), activity));
        boolean z2 = !z;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setView(linearLayout).setCancelable(z2).create();
        if (!z) {
            Button button2 = new Button(activity);
            button2.setText("Later");
            button2.setAllCaps(false);
            button2.setTextColor(-1579777);
            button2.setBackgroundColor(0);
            button2.setOnClickListener(new q7(4, alertDialogCreate));
            linearLayout.addView(button2, new LinearLayout.LayoutParams(-1, -2));
        }
        alertDialogCreate.setCanceledOnTouchOutside(z2);
        alertDialogCreate.show();
        scrollView.post(new c4(textView5, 19, scrollView));
        if (alertDialogCreate.getWindow() != null) {
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            alertDialogCreate.getWindow().addFlags(2);
            alertDialogCreate.getWindow().setDimAmount(0.72f);
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            alertDialogCreate.getWindow().setLayout(Math.max(1, Math.min(Math.round(520.0f * f2), (rect.width() > 0 ? rect.width() : activity.getResources().getDisplayMetrics().widthPixels) - (Math.max(0, Math.round(f4)) * 2))), Math.max(1, Math.min(Math.round(720.0f * f2), (rect.height() > 0 ? rect.height() : activity.getResources().getDisplayMetrics().heightPixels) - (Math.max(0, Math.round(f2 * 18.0f)) * 2))));
        }
        return alertDialogCreate;
    }

    public static String K(Context context) {
        Signature[] apkContentsSigners;
        String str = a;
        if (str != null) {
            return str;
        }
        synchronized (o6.class) {
            String str2 = a;
            if (str2 != null) {
                return str2;
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (Build.VERSION.SDK_INT >= 28) {
                    PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728);
                    apkContentsSigners = packageInfo.signingInfo != null ? packageInfo.signingInfo.getApkContentsSigners() : new Signature[0];
                } else {
                    apkContentsSigners = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                }
                if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                    a = I(apkContentsSigners[0].toByteArray());
                    return a;
                }
                return "";
            } catch (Exception unused) {
                return "";
            }
        }
    }

    public static boolean L(String str) {
        if (b20.b(str)) {
            if (str == null) {
                return true;
            }
            Matcher matcher = b20.b.matcher(str.toString().trim());
            if (!matcher.matches() || !"1".equals(matcher.group(1))) {
                return true;
            }
        }
        return false;
    }

    public static String M(Context context) {
        String str;
        String str2 = b;
        if (str2 != null) {
            return str2;
        }
        synchronized (o6.class) {
            try {
                String str3 = b;
                if (str3 != null) {
                    return str3;
                }
                String strB = B(context);
                if (strB != null && !strB.trim().isEmpty()) {
                    String strI = I((strB.trim() + ":" + context.getPackageName() + ":" + K(context)).getBytes(StandardCharsets.UTF_8));
                    if (strI.isEmpty()) {
                        str = "unknown-device";
                    } else {
                        str = "fc-" + strI.toLowerCase(Locale.US);
                    }
                    b = str;
                    return b;
                }
                b = "unknown-device";
                return b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int N(String str) {
        if (str == null) {
            return 0;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        String strTrim = str.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").replaceFirst(":$", "").trim();
        if (strTrim.matches("pick ?up(?: address| location)?")) {
            return 1;
        }
        return strTrim.matches("drop(?: off)?(?: address| location)?") ? 2 : 0;
    }

    public static TextView O(MainActivity mainActivity, String str, float f2, int i2, boolean z) {
        String str2;
        int i3;
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(f2);
        textView.setTextColor(i2);
        if (z) {
            str2 = "sans-serif-medium";
            i3 = 1;
        } else {
            str2 = "sans-serif";
            i3 = 0;
        }
        textView.setTypeface(Typeface.create(str2, i3));
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #17 {all -> 0x0177, blocks: (B:100:0x0155, B:102:0x0161, B:113:0x017a, B:114:0x017f), top: B:280:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x017a A[Catch: all -> 0x0177, TRY_ENTER, TryCatch #17 {all -> 0x0177, blocks: (B:100:0x0155, B:102:0x0161, B:113:0x017a, B:114:0x017f), top: B:280:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x018c A[Catch: IllegalStateException -> 0x0170, IOException -> 0x0172, FileNotFoundException -> 0x0175, TRY_LEAVE, TryCatch #35 {FileNotFoundException -> 0x0175, IOException -> 0x0172, IllegalStateException -> 0x0170, blocks: (B:98:0x014d, B:103:0x016b, B:122:0x018c, B:120:0x0189, B:119:0x0186), top: B:311:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c3 A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #30 {all -> 0x01d2, blocks: (B:138:0x01b7, B:140:0x01c3, B:149:0x01d5), top: B:298:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x01d5 A[Catch: all -> 0x01d2, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x01d2, blocks: (B:138:0x01b7, B:140:0x01c3, B:149:0x01d5), top: B:298:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:166:0x0201  */
    /* JADX WARN: Code duplicated, block: B:175:0x0221 A[Catch: all -> 0x0260, TryCatch #0 {all -> 0x0260, blocks: (B:173:0x021b, B:175:0x0221, B:176:0x0225, B:178:0x022b), top: B:261:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:178:0x022b A[Catch: all -> 0x0260, TRY_LEAVE, TryCatch #0 {all -> 0x0260, blocks: (B:173:0x021b, B:175:0x0221, B:176:0x0225, B:178:0x022b), top: B:261:0x021b }] */
    /* JADX WARN: Code duplicated, block: B:245:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:247:0x02b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x02be  */
    /* JADX WARN: Code duplicated, block: B:253:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:261:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x014d A[EXC_TOP_SPLITTER, PHI: r6
  0x014d: PHI (r6v28 char) = (r6v27 char), (r6v32 char), (r6v35 char) binds: [B:91:0x0141, B:94:0x0146, B:96:0x014a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0230 A[EDGE_INSN: B:312:0x0230->B:180:0x0230 BREAK  A[LOOP:0: B:176:0x0225->B:313:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea A[Catch: all -> 0x0103, IllegalStateException -> 0x0105, IOException -> 0x0107, TRY_LEAVE, TryCatch #38 {IOException -> 0x0107, IllegalStateException -> 0x0105, blocks: (B:51:0x00e0, B:53:0x00ea, B:66:0x0109, B:67:0x010e), top: B:307:0x00e0, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0109 A[Catch: all -> 0x0103, IllegalStateException -> 0x0105, IOException -> 0x0107, TRY_ENTER, TryCatch #38 {IOException -> 0x0107, IllegalStateException -> 0x0105, blocks: (B:51:0x00e0, B:53:0x00ea, B:66:0x0109, B:67:0x010e), top: B:307:0x00e0, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x013d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void P(Context context, u6 u6Var, y60 y60Var, boolean z) throws Throwable {
        byte[] bArr;
        ?? A;
        IOException iOException;
        int i2;
        ug[] ugVarArrI;
        ug[] ugVarArr;
        y60 y60Var2;
        ug[] ugVarArr2;
        ?? r6;
        byte[] bArr2;
        int i3;
        ?? r7;
        boolean z2;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i4;
        ?? r8;
        ?? r11;
        byte[] bArr4;
        boolean z3;
        ?? r9;
        ByteArrayOutputStream byteArrayOutputStream;
        int i5;
        char c2;
        int i6;
        tg tgVar;
        FileInputStream fileInputStreamA;
        boolean zEquals;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            boolean z4 = j2 == packageInfo.lastUpdateTime;
                            if (z4) {
                                y60Var.i(2, null);
                            }
                            if (z4) {
                                context.getPackageName();
                                c70.c(context, false);
                                return;
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            tg tgVar2 = new tg(assets, u6Var, y60Var, name, file2);
            byte[] bArr5 = tgVar2.c;
            if (bArr5 == null) {
                tgVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            } else if (!file2.exists()) {
                try {
                    if (file2.createNewFile()) {
                        tgVar2.f = true;
                        bArr = eq.j;
                        A = tgVar2.a(assets, "dexopt/baseline.prof");
                        if (A != 0) {
                            if (Arrays.equals(bArr, af0.w(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            ugVarArrI = eq.I(A, af0.w(A, 4), tgVar2.e);
                            A.close();
                            A = A;
                            tgVar2.g = ugVarArrI;
                        }
                        ugVarArr = tgVar2.g;
                        if (ugVarArr != null) {
                            i5 = Build.VERSION.SDK_INT;
                            c2 = 31;
                            if (i5 >= 31) {
                                fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA != null) {
                                    zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                    fileInputStreamA.close();
                                    tgVar = tgVar2;
                                    A = zEquals;
                                } else {
                                    if (fileInputStreamA != null) {
                                        fileInputStreamA.close();
                                    }
                                    tgVar = null;
                                    A = c2;
                                }
                                if (tgVar != null) {
                                    tgVar2 = tgVar;
                                }
                            } else {
                                c2 = 24;
                                if (i5 != 24) {
                                    A = 25;
                                    c2 = 25;
                                    if (i5 == 25) {
                                        fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                        if (fileInputStreamA != null) {
                                            zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                            if (zEquals) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                            fileInputStreamA.close();
                                            tgVar = tgVar2;
                                            A = zEquals;
                                        } else {
                                            if (fileInputStreamA != null) {
                                                fileInputStreamA.close();
                                            }
                                            tgVar = null;
                                            A = c2;
                                        }
                                        if (tgVar != null) {
                                            tgVar2 = tgVar;
                                        }
                                    }
                                } else {
                                    fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA != null) {
                                        zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                        if (zEquals) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                        fileInputStreamA.close();
                                        tgVar = tgVar2;
                                        A = zEquals;
                                    } else {
                                        if (fileInputStreamA != null) {
                                            fileInputStreamA.close();
                                        }
                                        tgVar = null;
                                        A = c2;
                                    }
                                    if (tgVar != null) {
                                        tgVar2 = tgVar;
                                    }
                                }
                            }
                        }
                        y60Var2 = tgVar2.b;
                        ugVarArr2 = tgVar2.g;
                        r6 = A;
                        if (ugVarArr2 != null) {
                            bArr4 = tgVar2.c;
                            r6 = A;
                            if (bArr4 != null) {
                                z3 = tgVar2.f;
                                if (z3) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (eq.T(byteArrayOutputStream, bArr4, ugVarArr2)) {
                                    tgVar2.h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r9 = byteArrayOutputStream;
                                    tgVar2.g = null;
                                    r6 = r9;
                                } else {
                                    y60Var2.i(5, null);
                                    tgVar2.g = null;
                                    byteArrayOutputStream.close();
                                    r6 = byteArrayOutputStream;
                                }
                            }
                        }
                        bArr2 = tgVar2.h;
                        if (bArr2 != null) {
                            if (tgVar2.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                            fileOutputStream = new FileOutputStream(tgVar2.d);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr3 = new byte[512];
                                    while (true) {
                                        i4 = byteArrayInputStream.read(bArr3);
                                        if (i4 > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr3, 0, i4);
                                    }
                                    r8 = 1;
                                    tgVar2.b(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    tgVar2.h = null;
                                    tgVar2.g = null;
                                    z2 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z2 = false;
                        r8 = 1;
                        if (z2) {
                            z(packageInfo, filesDir);
                        }
                        if (!z2) {
                        }
                        c70.c(context, r11);
                    }
                    tgVar2.b(4, null);
                } catch (IOException unused2) {
                    tgVar2.b(4, null);
                }
            } else if (file2.canWrite()) {
                tgVar2.f = true;
                bArr = eq.j;
                try {
                    A = tgVar2.a(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e2) {
                    y60Var.i(6, e2);
                    A = 0;
                } catch (IOException e3) {
                    y60Var.i(7, e3);
                    A = 0;
                }
                try {
                    if (A != 0) {
                        try {
                            if (Arrays.equals(bArr, af0.w(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            ugVarArrI = eq.I(A, af0.w(A, 4), tgVar2.e);
                            try {
                                A.close();
                                A = A;
                            } catch (IOException e4) {
                                IOException iOException2 = e4;
                                y60Var.i(7, iOException2);
                                A = iOException2;
                            }
                            tgVar2.g = ugVarArrI;
                        } catch (IOException e5) {
                            i2 = 7;
                            y60Var.i(7, e5);
                            try {
                                A.close();
                            } catch (IOException e6) {
                                iOException = e6;
                                y60Var.i(i2, iOException);
                                ugVarArrI = null;
                                A = A;
                                tgVar2.g = ugVarArrI;
                                ugVarArr = tgVar2.g;
                                if (ugVarArr != null) {
                                    i5 = Build.VERSION.SDK_INT;
                                    c2 = 31;
                                    if (i5 >= 31) {
                                        try {
                                            fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                try {
                                                    zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                    if (zEquals) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                    fileInputStreamA.close();
                                                    tgVar = tgVar2;
                                                    A = zEquals;
                                                } catch (Throwable th5) {
                                                    try {
                                                        fileInputStreamA.close();
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        th5.addSuppressed(th6);
                                                        throw th5;
                                                    }
                                                }
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                tgVar = null;
                                                A = c2;
                                            }
                                        } catch (FileNotFoundException e7) {
                                            e = e7;
                                            i6 = 9;
                                            y60Var.i(i6, e);
                                        } catch (IOException e8) {
                                            e = e8;
                                            i6 = 7;
                                            y60Var.i(i6, e);
                                        } catch (IllegalStateException e9) {
                                            tgVar2.g = null;
                                            y60Var.i(8, e9);
                                        }
                                        if (tgVar != null) {
                                            tgVar2 = tgVar;
                                        }
                                    } else {
                                        c2 = 24;
                                        if (i5 != 24) {
                                            A = 25;
                                            c2 = 25;
                                            if (i5 == 25) {
                                                fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                                if (fileInputStreamA != null) {
                                                    zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                    if (zEquals) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                    fileInputStreamA.close();
                                                    tgVar = tgVar2;
                                                    A = zEquals;
                                                } else {
                                                    if (fileInputStreamA != null) {
                                                        fileInputStreamA.close();
                                                    }
                                                    tgVar = null;
                                                    A = c2;
                                                }
                                                if (tgVar != null) {
                                                    tgVar2 = tgVar;
                                                }
                                            }
                                        } else {
                                            fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                if (zEquals) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                fileInputStreamA.close();
                                                tgVar = tgVar2;
                                                A = zEquals;
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                tgVar = null;
                                                A = c2;
                                            }
                                            if (tgVar != null) {
                                                tgVar2 = tgVar;
                                            }
                                        }
                                    }
                                }
                                y60Var2 = tgVar2.b;
                                ugVarArr2 = tgVar2.g;
                                r6 = A;
                                if (ugVarArr2 != null) {
                                    bArr4 = tgVar2.c;
                                    r6 = A;
                                    if (bArr4 != null) {
                                        z3 = tgVar2.f;
                                        if (z3) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(bArr);
                                                byteArrayOutputStream.write(bArr4);
                                                if (eq.T(byteArrayOutputStream, bArr4, ugVarArr2)) {
                                                    y60Var2.i(5, null);
                                                    tgVar2.g = null;
                                                    byteArrayOutputStream.close();
                                                    r6 = byteArrayOutputStream;
                                                } else {
                                                    tgVar2.h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    r9 = byteArrayOutputStream;
                                                    tgVar2.g = null;
                                                    r6 = r9;
                                                }
                                            } catch (Throwable th7) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    th7.addSuppressed(th8);
                                                    throw th7;
                                                }
                                            }
                                        } catch (IOException e10) {
                                            y60Var2.i(7, e10);
                                            r9 = z3;
                                        } catch (IllegalStateException e11) {
                                            y60Var2.i(8, e11);
                                            r9 = z3;
                                        }
                                    }
                                }
                                bArr2 = tgVar2.h;
                                if (bArr2 != null) {
                                    z2 = false;
                                    r8 = 1;
                                } else {
                                    try {
                                        if (tgVar2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                try {
                                                    try {
                                                        fileOutputStream = new FileOutputStream(tgVar2.d);
                                                        try {
                                                            try {
                                                                channel = fileOutputStream.getChannel();
                                                                try {
                                                                    fileLockTryLock = channel.tryLock();
                                                                    try {
                                                                        try {
                                                                            if (fileLockTryLock != null) {
                                                                                try {
                                                                                    if (fileLockTryLock.isValid()) {
                                                                                        bArr3 = new byte[512];
                                                                                        while (true) {
                                                                                            i4 = byteArrayInputStream.read(bArr3);
                                                                                            if (i4 > 0) {
                                                                                                break;
                                                                                            } else {
                                                                                                fileOutputStream.write(bArr3, 0, i4);
                                                                                            }
                                                                                        }
                                                                                        r8 = 1;
                                                                                        tgVar2.b(1, null);
                                                                                        fileLockTryLock.close();
                                                                                        channel.close();
                                                                                        fileOutputStream.close();
                                                                                        byteArrayInputStream.close();
                                                                                        tgVar2.h = null;
                                                                                        tgVar2.g = null;
                                                                                        z2 = true;
                                                                                    }
                                                                                } catch (Throwable th9) {
                                                                                    th = th9;
                                                                                    Throwable th10 = th;
                                                                                    if (fileLockTryLock == null) {
                                                                                        throw th10;
                                                                                    }
                                                                                    try {
                                                                                        fileLockTryLock.close();
                                                                                        throw th10;
                                                                                    } catch (Throwable th11) {
                                                                                        th10.addSuppressed(th11);
                                                                                        throw th10;
                                                                                    }
                                                                                }
                                                                            }
                                                                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                        }
                                                                    } catch (Throwable th13) {
                                                                        th = th13;
                                                                        Throwable th14 = th;
                                                                        if (channel == null) {
                                                                            throw th14;
                                                                        }
                                                                        try {
                                                                            channel.close();
                                                                            throw th14;
                                                                        } catch (Throwable th15) {
                                                                            th14.addSuppressed(th15);
                                                                            throw th14;
                                                                        }
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                }
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                th2 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th18) {
                                                                    th2.addSuppressed(th18);
                                                                    throw th2;
                                                                }
                                                            }
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            th2 = th;
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th20) {
                                                        th = th20;
                                                        th = th;
                                                        try {
                                                            byteArrayInputStream.close();
                                                            throw th;
                                                        } catch (Throwable th21) {
                                                            th.addSuppressed(th21);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    th = th;
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException e12) {
                                                e = e12;
                                                i3 = 6;
                                                r7 = r6;
                                                tgVar2.b(i3, e);
                                                tgVar2.h = null;
                                                tgVar2.g = null;
                                                z2 = false;
                                                r8 = r7;
                                            } catch (IOException e13) {
                                                e = e13;
                                                i3 = 7;
                                                r7 = r6;
                                                tgVar2.b(i3, e);
                                                tgVar2.h = null;
                                                tgVar2.g = null;
                                                z2 = false;
                                                r8 = r7;
                                            }
                                        } catch (FileNotFoundException e14) {
                                            e = e14;
                                            r6 = 1;
                                            i3 = 6;
                                            r7 = r6;
                                            tgVar2.b(i3, e);
                                            tgVar2.h = null;
                                            tgVar2.g = null;
                                            z2 = false;
                                            r8 = r7;
                                        } catch (IOException e15) {
                                            e = e15;
                                            r6 = 1;
                                            i3 = 7;
                                            r7 = r6;
                                            tgVar2.b(i3, e);
                                            tgVar2.h = null;
                                            tgVar2.g = null;
                                            z2 = false;
                                            r8 = r7;
                                        }
                                    } catch (Throwable th23) {
                                        tgVar2.h = null;
                                        tgVar2.g = null;
                                        throw th23;
                                    }
                                }
                                if (z2) {
                                    z(packageInfo, filesDir);
                                }
                                if (!z2) {
                                    r11 = 0;
                                } else {
                                    r11 = 0;
                                }
                                c70.c(context, r11);
                            }
                            ugVarArrI = null;
                            A = A;
                        } catch (IllegalStateException e16) {
                            try {
                                y60Var.i(8, e16);
                                try {
                                    A.close();
                                } catch (IOException e17) {
                                    iOException = e17;
                                    i2 = 7;
                                    y60Var.i(i2, iOException);
                                    ugVarArrI = null;
                                    A = A;
                                    tgVar2.g = ugVarArrI;
                                    ugVarArr = tgVar2.g;
                                    if (ugVarArr != null) {
                                        i5 = Build.VERSION.SDK_INT;
                                        c2 = 31;
                                        if (i5 >= 31) {
                                            fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                            if (fileInputStreamA != null) {
                                                zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                if (zEquals) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                fileInputStreamA.close();
                                                tgVar = tgVar2;
                                                A = zEquals;
                                            } else {
                                                if (fileInputStreamA != null) {
                                                    fileInputStreamA.close();
                                                }
                                                tgVar = null;
                                                A = c2;
                                            }
                                            if (tgVar != null) {
                                                tgVar2 = tgVar;
                                            }
                                        } else {
                                            c2 = 24;
                                            if (i5 != 24) {
                                                A = 25;
                                                c2 = 25;
                                                if (i5 == 25) {
                                                    fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                                    if (fileInputStreamA != null) {
                                                        zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                        if (zEquals) {
                                                            throw new IllegalStateException("Invalid magic");
                                                        }
                                                        tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                        fileInputStreamA.close();
                                                        tgVar = tgVar2;
                                                        A = zEquals;
                                                    } else {
                                                        if (fileInputStreamA != null) {
                                                            fileInputStreamA.close();
                                                        }
                                                        tgVar = null;
                                                        A = c2;
                                                    }
                                                    if (tgVar != null) {
                                                        tgVar2 = tgVar;
                                                    }
                                                }
                                            } else {
                                                fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                                if (fileInputStreamA != null) {
                                                    zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                                    if (zEquals) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                                    fileInputStreamA.close();
                                                    tgVar = tgVar2;
                                                    A = zEquals;
                                                } else {
                                                    if (fileInputStreamA != null) {
                                                        fileInputStreamA.close();
                                                    }
                                                    tgVar = null;
                                                    A = c2;
                                                }
                                                if (tgVar != null) {
                                                    tgVar2 = tgVar;
                                                }
                                            }
                                        }
                                    }
                                    y60Var2 = tgVar2.b;
                                    ugVarArr2 = tgVar2.g;
                                    r6 = A;
                                    if (ugVarArr2 != null) {
                                        bArr4 = tgVar2.c;
                                        r6 = A;
                                        if (bArr4 != null) {
                                            z3 = tgVar2.f;
                                            if (z3) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr4);
                                            if (eq.T(byteArrayOutputStream, bArr4, ugVarArr2)) {
                                                y60Var2.i(5, null);
                                                tgVar2.g = null;
                                                byteArrayOutputStream.close();
                                                r6 = byteArrayOutputStream;
                                            } else {
                                                tgVar2.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                r9 = byteArrayOutputStream;
                                                tgVar2.g = null;
                                                r6 = r9;
                                            }
                                        }
                                    }
                                    bArr2 = tgVar2.h;
                                    if (bArr2 != null) {
                                        if (tgVar2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        fileOutputStream = new FileOutputStream(tgVar2.d);
                                        channel = fileOutputStream.getChannel();
                                        fileLockTryLock = channel.tryLock();
                                        if (fileLockTryLock != null) {
                                            if (fileLockTryLock.isValid()) {
                                                bArr3 = new byte[512];
                                                while (true) {
                                                    i4 = byteArrayInputStream.read(bArr3);
                                                    if (i4 > 0) {
                                                        break;
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr3, 0, i4);
                                                }
                                                r8 = 1;
                                                tgVar2.b(1, null);
                                                fileLockTryLock.close();
                                                channel.close();
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                tgVar2.h = null;
                                                tgVar2.g = null;
                                                z2 = true;
                                            }
                                        }
                                        throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                    }
                                    z2 = false;
                                    r8 = 1;
                                    if (z2) {
                                        z(packageInfo, filesDir);
                                    }
                                    if (!z2) {
                                        r11 = 0;
                                    } else {
                                        r11 = 0;
                                    }
                                    c70.c(context, r11);
                                }
                                ugVarArrI = null;
                                A = A;
                            } catch (Throwable th24) {
                                th = th24;
                                Throwable th25 = th;
                                try {
                                    A.close();
                                    throw th25;
                                } catch (IOException e18) {
                                    y60Var.i(7, e18);
                                    throw th25;
                                }
                            }
                        }
                    }
                    ugVarArr = tgVar2.g;
                    if (ugVarArr != null) {
                        i5 = Build.VERSION.SDK_INT;
                        c2 = 31;
                        if (i5 >= 31) {
                            fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                            if (fileInputStreamA != null) {
                                zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                if (zEquals) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                fileInputStreamA.close();
                                tgVar = tgVar2;
                                A = zEquals;
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                }
                                tgVar = null;
                                A = c2;
                            }
                            if (tgVar != null) {
                                tgVar2 = tgVar;
                            }
                        } else {
                            c2 = 24;
                            if (i5 != 24) {
                                A = 25;
                                c2 = 25;
                                if (i5 == 25) {
                                    fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA != null) {
                                        zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                        if (zEquals) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                        fileInputStreamA.close();
                                        tgVar = tgVar2;
                                        A = zEquals;
                                    } else {
                                        if (fileInputStreamA != null) {
                                            fileInputStreamA.close();
                                        }
                                        tgVar = null;
                                        A = c2;
                                    }
                                    if (tgVar != null) {
                                        tgVar2 = tgVar;
                                    }
                                }
                            } else {
                                fileInputStreamA = tgVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA != null) {
                                    zEquals = Arrays.equals(eq.k, af0.w(fileInputStreamA, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    tgVar2.g = eq.F(fileInputStreamA, af0.w(fileInputStreamA, 4), bArr5, ugVarArr);
                                    fileInputStreamA.close();
                                    tgVar = tgVar2;
                                    A = zEquals;
                                } else {
                                    if (fileInputStreamA != null) {
                                        fileInputStreamA.close();
                                    }
                                    tgVar = null;
                                    A = c2;
                                }
                                if (tgVar != null) {
                                    tgVar2 = tgVar;
                                }
                            }
                        }
                    }
                    y60Var2 = tgVar2.b;
                    ugVarArr2 = tgVar2.g;
                    r6 = A;
                    if (ugVarArr2 != null) {
                        bArr4 = tgVar2.c;
                        r6 = A;
                        if (bArr4 != null) {
                            z3 = tgVar2.f;
                            if (z3) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr);
                            byteArrayOutputStream.write(bArr4);
                            if (eq.T(byteArrayOutputStream, bArr4, ugVarArr2)) {
                                y60Var2.i(5, null);
                                tgVar2.g = null;
                                byteArrayOutputStream.close();
                                r6 = byteArrayOutputStream;
                            } else {
                                tgVar2.h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                r9 = byteArrayOutputStream;
                                tgVar2.g = null;
                                r6 = r9;
                            }
                        }
                    }
                    bArr2 = tgVar2.h;
                    if (bArr2 != null) {
                        if (tgVar2.f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                        fileOutputStream = new FileOutputStream(tgVar2.d);
                        channel = fileOutputStream.getChannel();
                        fileLockTryLock = channel.tryLock();
                        if (fileLockTryLock != null) {
                            if (fileLockTryLock.isValid()) {
                                bArr3 = new byte[512];
                                while (true) {
                                    i4 = byteArrayInputStream.read(bArr3);
                                    if (i4 > 0) {
                                        break;
                                        break;
                                    }
                                    fileOutputStream.write(bArr3, 0, i4);
                                }
                                r8 = 1;
                                tgVar2.b(1, null);
                                fileLockTryLock.close();
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                tgVar2.h = null;
                                tgVar2.g = null;
                                z2 = true;
                            }
                        }
                        throw new IOException("Unable to acquire a lock on the underlying file channel.");
                    }
                    z2 = false;
                    r8 = 1;
                    if (z2) {
                        z(packageInfo, filesDir);
                    }
                    if (!z2 && z) {
                        r11 = r8;
                    }
                    c70.c(context, r11);
                } catch (Throwable th26) {
                    th = th26;
                }
            } else {
                tgVar2.b(4, null);
            }
            r11 = 0;
            c70.c(context, r11);
        } catch (PackageManager.NameNotFoundException e19) {
            y60Var.i(7, e19);
            c70.c(context, false);
        }
    }

    public static boolean a(String str, String str2, boolean z) {
        if (!z || str == null || str.trim().isEmpty()) {
            return true;
        }
        if (str2 == null || str2.trim().isEmpty()) {
            return false;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        for (String str3 : str.split("[\\r\\n]+")) {
            String lowerCase2 = str3.trim().toLowerCase(Locale.ROOT);
            if (!lowerCase2.isEmpty() && lowerCase.contains(lowerCase2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(boolean z, boolean z2, boolean z3, int i2, int i3, int i4, boolean z4, int i5, int i6, boolean z5) {
        return z && z2 && z3 && i2 == i3 && i4 == 1 && z4 && i5 > 0 && i5 <= i6 && z5;
    }

    public static void c(SharedPreferences sharedPreferences, JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("latestVersionCode")) {
            return;
        }
        SharedPreferences.Editor editorPutString = sharedPreferences.edit().putString("mandatoryUpdateConfig", jSONObject.toString());
        if (jSONObject.optBoolean("forceUpdate", false) && jSONObject.optInt("latestVersionCode", 0) > 116) {
            editorPutString.putBoolean("autoAccept", false);
        }
        editorPutString.apply();
    }

    public static final boolean d(int i2, int i3, int i4, byte[] bArr, byte[] bArr2) {
        yn0.m(bArr, "a");
        yn0.m(bArr2, "b");
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    public static String e(int i2, int i3, int i4) {
        if (i2 < 31) {
            if (i3 <= 0 || i4 <= 0) {
                throw new IllegalArgumentException("Invalid Ola tap coordinates");
            }
            return "input tap " + i3 + " " + i4 + " >/dev/null 2>&1";
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new IllegalArgumentException("Invalid Ola tap coordinates");
        }
        return "cmd input tap " + i3 + " " + i4 + " >/dev/null 2>&1 || input tap " + i3 + " " + i4 + " >/dev/null 2>&1";
    }

    public static LinearLayout f(MainActivity mainActivity, String str) {
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, r(mainActivity, 5.0f), 0, r(mainActivity, 5.0f));
        TextView textViewO = O(mainActivity, "✓", 13.0f, -1, true);
        textViewO.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(mainActivity.getColor(R.color.colorGreen));
        gradientDrawable.setCornerRadius(r(mainActivity, 12.0f));
        textViewO.setBackground(gradientDrawable);
        linearLayout.addView(textViewO, new LinearLayout.LayoutParams(r(mainActivity, 24.0f), r(mainActivity, 24.0f)));
        TextView textViewO2 = O(mainActivity, str, 14.0f, mainActivity.getColor(R.color.colorOnSurface), false);
        textViewO2.setPadding(r(mainActivity, 12.0f), 0, 0, 0);
        linearLayout.addView(textViewO2);
        return linearLayout;
    }

    public static final void g(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    public static int h(int i2, int i3, int i4, int i5) {
        return Math.max(i3, Math.min(i2, Math.max(i3, i4 - i5)));
    }

    public static boolean j(float f2, float f3, String str, String str2) {
        return (f2 < 0.0f || f3 < 0.0f || str == null || str.trim().isEmpty() || str2 == null || str2.trim().isEmpty() || str.trim().equalsIgnoreCase(str2.trim())) ? false : true;
    }

    public static boolean k(int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return z && ((i2 & 1) == 0 || z2) && (((i2 & 2) == 0 || z3) && (((i2 & 4) == 0 || z4) && ((i2 & 8) == 0 || z5)));
    }

    public static String l() {
        String str = Build.MANUFACTURER;
        String strTrim = str == null ? "" : str.replaceAll("[\\p{Cntrl}]", "").trim();
        String str2 = Build.MODEL;
        String strTrim2 = str2 != null ? str2.replaceAll("[\\p{Cntrl}]", "").trim() : "";
        Locale locale = Locale.US;
        if (strTrim2.toLowerCase(locale).startsWith(strTrim.toLowerCase(locale))) {
            return strTrim2;
        }
        return (strTrim + " " + strTrim2).trim();
    }

    public static String[] m(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Invalid Ola tap coordinates");
        }
        return new String[]{"input", "tap", String.valueOf(i2), String.valueOf(i3)};
    }

    public static boolean n(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = lp0.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = kp0.d;
        kp0 kp0Var = (kp0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (kp0Var == null) {
            kp0Var = new kp0();
            kp0Var.a = null;
            kp0Var.b = null;
            kp0Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, kp0Var);
        }
        WeakReference weakReference2 = kp0Var.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        kp0Var.c = new WeakReference(keyEvent);
        if (kp0Var.b == null) {
            kp0Var.b = new SparseArray();
        }
        SparseArray sparseArray = kp0Var.b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        th0.n(arrayList.get(size));
        throw null;
    }

    public static boolean o(ss ssVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        if (ssVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return ssVar.d(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window = activity.getWindow();
            if (window.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!i) {
                        try {
                            j = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        i = true;
                    }
                    Method method = j;
                    if (method != null) {
                        try {
                            Object objInvoke = method.invoke(actionBar, keyEvent);
                            if (objInvoke != null && ((Boolean) objInvoke).booleanValue()) {
                                return true;
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
            }
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (lp0.b(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && lp0.b(view, keyEvent)) || ssVar.d(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!k) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                l = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            k = true;
        }
        Field field = l;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
                onKeyListener = null;
            }
        } else {
            onKeyListener = null;
        }
        if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window2 = dialog.getWindow();
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (lp0.b(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
    }

    public static int p(String str, float f2, float f3, float f4, float f5) {
        int i2 = 1;
        boolean z = "distance".equals(str) || "fare_distance".equals(str);
        if ((!z || f2 <= 0.0f) && f4 <= 0.0f) {
            i2 = 0;
        }
        return i2 | (((z && f3 > 0.0f) || f5 > 0.0f) ? 2 : 0);
    }

    public static boolean q(String str, float f2, float f3, float f4, float f5) {
        return f4 > 0.0f || f5 > 0.0f || ((f2 > 0.0f || f3 > 0.0f) && ("distance".equals(str) || "fare_distance".equals(str)));
    }

    public static int r(MainActivity mainActivity, float f2) {
        return Math.round(f2 * mainActivity.getResources().getDisplayMetrics().density);
    }

    public static void s(int i2, int i3, w2 w2Var) {
        int i4 = 1 << (i3 - 1);
        int i5 = (i2 & i4) != 0 ? 1 : 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i2 & i4) != 0 ? 1 : 0;
            if (i5 == i8) {
                i6++;
            } else {
                for (int i9 = 0; i9 < i6; i9++) {
                    int i10 = w2Var.g;
                    w2Var.g = i10 + 1;
                    ((byte[]) w2Var.h)[i10] = (byte) i5;
                }
                w2Var.getClass();
                i6 = 1;
                i5 = i8;
            }
            i4 >>= 1;
        }
        for (int i11 = 0; i11 < i6; i11++) {
            int i12 = w2Var.g;
            w2Var.g = i12 + 1;
            ((byte[]) w2Var.h)[i12] = (byte) i5;
        }
        w2Var.getClass();
    }

    public static boolean t(String str, float f2, float f3) {
        return f3 > 0.0f || (f2 > 0.0f && ("fare".equals(str) || "fare_distance".equals(str)));
    }

    public static ArrayList u(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < toolbar.getChildCount(); i2++) {
            View childAt = toolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static boolean v(String str) {
        return va0.l0("rapido", "ac", str) || va0.B(str, "rapido") || va0.l0("rapido", "confirmed", str);
    }

    public static boolean w(String str) {
        return va0.l0("porter", "accept", str);
    }

    public static boolean x(float f2, float f3) {
        return Float.isFinite(f2) && Float.isFinite(f3) && f2 >= 0.0f && f3 >= 0.0f && Math.abs(f2 - f3) <= 0.01f;
    }

    public static boolean y(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        String strM = M(context);
        String strB = B(context);
        if (oo0.g(str)) {
            return false;
        }
        String strTrim = str.trim();
        if ("unknown-device".equals(strTrim)) {
            return false;
        }
        return (!oo0.g(strM) && strTrim.equals(strM.trim())) || (!oo0.g(strB) && strTrim.equals(strB.trim()));
    }

    public static void z(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public abstract List i(String str, List list);
}
