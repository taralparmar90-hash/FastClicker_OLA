package x;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class q8 {
    public static final String d;
    public static final String e;
    public static final q8 f;
    public static final q8 g;
    public final boolean a;
    public final int b;
    public final zj0 c;

    static {
        ak0 ak0Var = bk0.c;
        d = Character.toString((char) 8206);
        e = Character.toString((char) 8207);
        f = new q8(false, 2, ak0Var);
        g = new q8(true, 2, ak0Var);
    }

    public q8(boolean z, int i, zj0 zj0Var) {
        this.a = z;
        this.b = i;
        this.c = zj0Var;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        p8 p8Var = new p8(charSequence);
        p8Var.c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = p8Var.c;
            if (i4 < p8Var.b && i == 0) {
                CharSequence charSequence2 = p8Var.a;
                char cCharAt = charSequence2.charAt(i4);
                p8Var.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, p8Var.c);
                    p8Var.c = Character.charCount(iCodePointAt) + p8Var.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    p8Var.c++;
                    char c = p8Var.d;
                    directionality = c < 1792 ? p8.e[c] : Character.getDirectionality(c);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i2 != 0) {
            return i2;
        }
        while (p8Var.c > 0) {
            switch (p8Var.a()) {
                case 14:
                case 15:
                    if (i == i3) {
                        return -1;
                    }
                    i3--;
                    break;
                case 16:
                case 17:
                    if (i == i3) {
                        return 1;
                    }
                    i3--;
                    break;
                case 18:
                    i3++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        p8 p8Var = new p8(charSequence);
        p8Var.c = p8Var.b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (p8Var.c > 0) {
                byte bA = p8Var.a();
                if (bA == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence, zj0 zj0Var) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = zj0Var.b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = this.b & 2;
        String str2 = "";
        String str3 = e;
        String str4 = d;
        boolean z = this.a;
        if (i != 0) {
            boolean zB2 = (zB ? bk0.b : bk0.a).b(charSequence.length(), charSequence);
            if (z || !(zB2 || a(charSequence) == 1)) {
                str = (!z || (zB2 && a(charSequence) != -1)) ? "" : str3;
            } else {
                str = str4;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != z) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? bk0.b : bk0.a).b(charSequence.length(), charSequence);
        if (!z && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
