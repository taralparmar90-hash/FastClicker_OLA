package x;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class jm0 {
    public final Context a;
    public TextToSpeech b;
    public volatile boolean c = false;
    public volatile String d = "";

    public jm0(Context context) {
        this.a = context.getApplicationContext();
    }

    public static String d(String str) {
        String strTrim = str.replaceAll("\\s+", " ").trim();
        return strTrim.length() > 90 ? strTrim.substring(0, 90) : strTrim;
    }

    public static String g(float f) {
        double d = f;
        return d == Math.rint(d) ? String.valueOf((int) f) : String.format(Locale.US, "%.1f", Float.valueOf(f));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4  */
    public final void a(we0 we0Var, String str, String str2, String str3, boolean z) {
        String strTrim;
        String str4;
        String strTrim2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean zEquals = "hi".equals(str2);
        if (str.isEmpty()) {
            str = "Ride";
        }
        if (z) {
            strTrim2 = str.concat(zEquals ? " ki ride miss ho gayi." : " ride was missed.");
        } else {
            StringBuilder sb = new StringBuilder();
            if (str3 == null || str3.isEmpty()) {
                strTrim = "";
            } else {
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                StringBuilder sb2 = new StringBuilder();
                if (lowerCase.contains("fare not detected")) {
                    str5 = zEquals ? "Fare detect nahi hua. " : "Fare not detected. ";
                } else {
                    if (lowerCase.contains("fare")) {
                        str5 = zEquals ? "Fare kam tha. " : "Fare was low. ";
                    }
                    if (lowerCase.contains("pickup not detected")) {
                        if (lowerCase.contains("pickup")) {
                            if (zEquals) {
                                str6 = "Pickup door tha. ";
                            } else {
                                str6 = "Pickup was far. ";
                            }
                        }
                        if (lowerCase.contains("drop area")) {
                            if (zEquals) {
                                str9 = "Drop area match nahi hua. ";
                            } else {
                                str9 = "Drop area not matched. ";
                            }
                            sb2.append(str9);
                        }
                        if (lowerCase.contains("drop not detected")) {
                            if (lowerCase.matches(".*\\bdrop [0-9].*")) {
                                if (zEquals) {
                                    str7 = "Drop chhota tha. ";
                                } else {
                                    str7 = "Drop was short. ";
                                }
                            }
                            if (lowerCase.contains("plan")) {
                                if (zEquals) {
                                    str8 = "Plan mein allowed nahi. ";
                                } else {
                                    str8 = "Not allowed in plan. ";
                                }
                                sb2.append(str8);
                            }
                            strTrim = sb2.toString().trim();
                        } else if (zEquals) {
                            str7 = "Drop detect nahi hua. ";
                        } else {
                            str7 = "Drop not detected. ";
                        }
                        sb2.append(str7);
                        if (lowerCase.contains("plan")) {
                            if (zEquals) {
                                str8 = "Plan mein allowed nahi. ";
                            } else {
                                str8 = "Not allowed in plan. ";
                            }
                            sb2.append(str8);
                        }
                        strTrim = sb2.toString().trim();
                    } else if (zEquals) {
                        str6 = "Pickup detect nahi hua. ";
                    } else {
                        str6 = "Pickup not detected. ";
                    }
                    sb2.append(str6);
                    if (lowerCase.contains("drop area")) {
                        if (zEquals) {
                            str9 = "Drop area match nahi hua. ";
                        } else {
                            str9 = "Drop area not matched. ";
                        }
                        sb2.append(str9);
                    }
                    if (lowerCase.contains("drop not detected")) {
                        if (lowerCase.matches(".*\\bdrop [0-9].*")) {
                            if (zEquals) {
                                str7 = "Drop chhota tha. ";
                            } else {
                                str7 = "Drop was short. ";
                            }
                        }
                        if (lowerCase.contains("plan")) {
                            if (zEquals) {
                                str8 = "Plan mein allowed nahi. ";
                            } else {
                                str8 = "Not allowed in plan. ";
                            }
                            sb2.append(str8);
                        }
                        strTrim = sb2.toString().trim();
                    } else if (zEquals) {
                        str7 = "Drop detect nahi hua. ";
                    } else {
                        str7 = "Drop not detected. ";
                    }
                    sb2.append(str7);
                    if (lowerCase.contains("plan")) {
                        if (zEquals) {
                            str8 = "Plan mein allowed nahi. ";
                        } else {
                            str8 = "Not allowed in plan. ";
                        }
                        sb2.append(str8);
                    }
                    strTrim = sb2.toString().trim();
                }
                sb2.append(str5);
                if (lowerCase.contains("pickup not detected")) {
                    if (lowerCase.contains("pickup")) {
                        if (zEquals) {
                            str6 = "Pickup door tha. ";
                        } else {
                            str6 = "Pickup was far. ";
                        }
                    }
                    if (lowerCase.contains("drop area")) {
                        if (zEquals) {
                            str9 = "Drop area match nahi hua. ";
                        } else {
                            str9 = "Drop area not matched. ";
                        }
                        sb2.append(str9);
                    }
                    if (lowerCase.contains("drop not detected")) {
                        if (lowerCase.matches(".*\\bdrop [0-9].*")) {
                            if (zEquals) {
                                str7 = "Drop chhota tha. ";
                            } else {
                                str7 = "Drop was short. ";
                            }
                        }
                        if (lowerCase.contains("plan")) {
                            if (zEquals) {
                                str8 = "Plan mein allowed nahi. ";
                            } else {
                                str8 = "Not allowed in plan. ";
                            }
                            sb2.append(str8);
                        }
                        strTrim = sb2.toString().trim();
                    } else if (zEquals) {
                        str7 = "Drop detect nahi hua. ";
                    } else {
                        str7 = "Drop not detected. ";
                    }
                    sb2.append(str7);
                    if (lowerCase.contains("plan")) {
                        if (zEquals) {
                            str8 = "Plan mein allowed nahi. ";
                        } else {
                            str8 = "Not allowed in plan. ";
                        }
                        sb2.append(str8);
                    }
                    strTrim = sb2.toString().trim();
                } else if (zEquals) {
                    str6 = "Pickup detect nahi hua. ";
                } else {
                    str6 = "Pickup not detected. ";
                }
                sb2.append(str6);
                if (lowerCase.contains("drop area")) {
                    if (zEquals) {
                        str9 = "Drop area match nahi hua. ";
                    } else {
                        str9 = "Drop area not matched. ";
                    }
                    sb2.append(str9);
                }
                if (lowerCase.contains("drop not detected")) {
                    if (lowerCase.matches(".*\\bdrop [0-9].*")) {
                        if (zEquals) {
                            str7 = "Drop chhota tha. ";
                        } else {
                            str7 = "Drop was short. ";
                        }
                    }
                    if (lowerCase.contains("plan")) {
                        if (zEquals) {
                            str8 = "Plan mein allowed nahi. ";
                        } else {
                            str8 = "Not allowed in plan. ";
                        }
                        sb2.append(str8);
                    }
                    strTrim = sb2.toString().trim();
                } else if (zEquals) {
                    str7 = "Drop detect nahi hua. ";
                } else {
                    str7 = "Drop not detected. ";
                }
                sb2.append(str7);
                if (lowerCase.contains("plan")) {
                    if (zEquals) {
                        str8 = "Plan mein allowed nahi. ";
                    } else {
                        str8 = "Not allowed in plan. ";
                    }
                    sb2.append(str8);
                }
                strTrim = sb2.toString().trim();
            }
            sb.append(str);
            if (zEquals) {
                sb.append(" ki ride filter se skip hui.");
                if (!strTrim.isEmpty()) {
                    sb.append(" ");
                    sb.append(strTrim);
                } else if (we0Var != null && we0Var.f >= 0.0f) {
                    sb.append(" Fare ");
                    sb.append((int) we0Var.f);
                    str4 = " rupaye.";
                    sb.append(str4);
                }
            } else {
                sb.append(" ride skipped by filter.");
                if (!strTrim.isEmpty()) {
                    sb.append(" ");
                    sb.append(strTrim);
                } else if (we0Var != null && we0Var.f >= 0.0f) {
                    sb.append(" Fare ");
                    sb.append((int) we0Var.f);
                    str4 = " rupees.";
                    sb.append(str4);
                }
            }
            strTrim2 = sb.toString().trim();
        }
        if (strTrim2.isEmpty()) {
            return;
        }
        f(strTrim2, zEquals ? "hi" : "en");
    }

    public final void b(we0 we0Var, String str, String str2) {
        String strTrim;
        if (we0Var == null) {
            return;
        }
        boolean zEquals = "hi".equals(str2);
        if (zEquals) {
            if (str.isEmpty()) {
                str = "Nayi";
            }
            StringBuilder sb = new StringBuilder("Badhai ho! ");
            sb.append(str);
            sb.append(" ki ride accept ho gayi hai. ");
            if (we0Var.f >= 0.0f) {
                sb.append("Kiraya, ");
                sb.append((int) we0Var.f);
                sb.append(" rupaye. ");
            }
            if (we0Var.g >= 0.0f) {
                sb.append("Pickup ");
                sb.append(g(we0Var.g));
                sb.append(" kilometre door hai. ");
            }
            String str3 = we0Var.i;
            if (str3 != null && !str3.trim().isEmpty()) {
                sb.append("Pickup ka pata, ");
                sb.append(d(we0Var.i));
                sb.append(". ");
            }
            if (we0Var.h >= 0.0f) {
                sb.append("Drop ");
                sb.append(g(we0Var.h));
                sb.append(" kilometre ka hai. ");
            }
            String str4 = we0Var.j;
            if (str4 != null && !str4.trim().isEmpty()) {
                sb.append("Drop ka pata, ");
                sb.append(d(we0Var.j));
                sb.append(". ");
            }
            sb.append("Aapki yatra shubh ho!");
            strTrim = sb.toString().trim();
        } else {
            if (str.isEmpty()) {
                str = "New";
            }
            StringBuilder sb2 = new StringBuilder("Congratulations! ");
            sb2.append(str);
            sb2.append(" ride accepted. ");
            if (we0Var.f >= 0.0f) {
                sb2.append("Fare, ");
                sb2.append((int) we0Var.f);
                sb2.append(" rupees. ");
            }
            if (we0Var.g >= 0.0f) {
                sb2.append("Pickup is ");
                sb2.append(g(we0Var.g));
                sb2.append(" kilometre away. ");
            }
            String str5 = we0Var.i;
            if (str5 != null && !str5.trim().isEmpty()) {
                sb2.append("Pickup location, ");
                sb2.append(d(we0Var.i));
                sb2.append(". ");
            }
            if (we0Var.h >= 0.0f) {
                sb2.append("Drop is ");
                sb2.append(g(we0Var.h));
                sb2.append(" kilometre. ");
            }
            String str6 = we0Var.j;
            if (str6 != null && !str6.trim().isEmpty()) {
                sb2.append("Drop location, ");
                sb2.append(d(we0Var.j));
                sb2.append(". ");
            }
            sb2.append("Have a safe trip!");
            strTrim = sb2.toString().trim();
        }
        if (strTrim.isEmpty()) {
            return;
        }
        f(strTrim, zEquals ? "hi" : "en");
    }

    public final void c(String str) {
        if (this.b == null || str.equals(this.d)) {
            return;
        }
        try {
            int language = this.b.setLanguage("hi".equals(str) ? new Locale("hi", "IN") : new Locale("en", "IN"));
            if (language == -1 || language == -2) {
                this.b.setLanguage(new Locale("en", "IN"));
            }
            this.d = str;
        } catch (Exception unused) {
        }
    }

    public final synchronized void e() {
        try {
            if (this.b != null) {
                return;
            }
            try {
                this.b = new TextToSpeech(this.a, new TextToSpeech.OnInitListener() { // from class: x.im0
                    @Override // android.speech.tts.TextToSpeech.OnInitListener
                    public final void onInit(int i) {
                        jm0 jm0Var = this.a;
                        if (i != 0) {
                            jm0Var.getClass();
                            return;
                        }
                        TextToSpeech textToSpeech = jm0Var.b;
                        if (textToSpeech != null) {
                            try {
                                textToSpeech.setSpeechRate(1.0f);
                            } catch (Exception unused) {
                            }
                            try {
                                jm0Var.b.setPitch(1.0f);
                            } catch (Exception unused2) {
                            }
                            jm0Var.c = true;
                        }
                    }
                });
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f(String str, String str2) {
        try {
            if (this.c && this.b != null) {
                c(str2);
                this.b.speak(str, 0, null, "fc_ride_" + System.currentTimeMillis());
                return;
            }
            e();
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
