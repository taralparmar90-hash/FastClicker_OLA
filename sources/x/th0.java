package x;

import android.content.SharedPreferences;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.EditText;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class th0 {
    public static /* synthetic */ String A(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i != 2) {
            return i != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    public static /* synthetic */ String B(int i) {
        if (i == 1) {
            return "REMOVED";
        }
        if (i == 2) {
            return "VISIBLE";
        }
        if (i != 3) {
            return i != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    public static final void a(int i, View view) {
        int i2;
        if (i == 0) {
            throw null;
        }
        int i3 = i - 1;
        if (i3 == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i3 == 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(view);
            }
            i2 = 0;
        } else if (i3 == 2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(view);
            }
            i2 = 8;
        } else {
            if (i3 != 3) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(view);
            }
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        throw new IllegalArgumentException(f("Unknown visibility ", i));
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static /* synthetic */ long d(int i) {
        if (i == 1) {
            return 0L;
        }
        if (i == 2) {
            return 1L;
        }
        if (i == 3) {
            return 2L;
        }
        if (i == 4) {
            return 3L;
        }
        if (i == 5) {
            return 4L;
        }
        throw null;
    }

    public static String e(EditText editText) {
        return editText.getText().toString().trim();
    }

    public static String f(String str, int i) {
        return str + i;
    }

    public static String g(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void k(SharedPreferences sharedPreferences, String str, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).apply();
    }

    public static /* synthetic */ void l(Parcelable parcelable) {
        if (parcelable != null) {
            throw new ClassCastException();
        }
    }

    public static void m(MainActivity mainActivity, int i, Button button) {
        button.setOnClickListener(new rw(mainActivity, i));
    }

    public static /* synthetic */ void n(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void o(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ boolean p(AtomicReference atomicReference, AccessibilityEvent accessibilityEvent) {
        while (!atomicReference.compareAndSet(null, accessibilityEvent)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static String q(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ void r(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case LinkWire.F_EXIT /* 3 */:
                return "TOP";
            case LinkWire.F_ERROR /* 4 */:
                return "RIGHT";
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return "BOTTOM";
            case LinkWire.F_DESTROY /* 6 */:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "FIXED";
        }
        if (i == 2) {
            return "WRAP_CONTENT";
        }
        if (i == 3) {
            return "MATCH_CONSTRAINT";
        }
        if (i == 4) {
            return "MATCH_PARENT";
        }
        throw null;
    }

    public static /* synthetic */ int u(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String v(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "HORIZONTAL_DIMENSION";
            case LinkWire.F_EXIT /* 3 */:
                return "VERTICAL_DIMENSION";
            case LinkWire.F_ERROR /* 4 */:
                return "LEFT";
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return "RIGHT";
            case LinkWire.F_DESTROY /* 6 */:
                return "TOP";
            case 7:
                return "BOTTOM";
            case 8:
                return "BASELINE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String w(int i) {
        if (i == 1) {
            return "DONE";
        }
        if (i != 2) {
            return i != 3 ? "null" : "FAILED";
        }
        return "NOTHING";
    }

    public static /* synthetic */ String x(int i) {
        if (i == 1) {
            return "DONE";
        }
        if (i == 2) {
            return "ALREADY";
        }
        if (i == 3) {
            return "NOT_FOUND";
        }
        if (i != 4) {
            return i != 5 ? "null" : "FAILED";
        }
        return "NO_SWITCH";
    }

    public static /* synthetic */ String y(int i) {
        if (i == 1) {
            return "COLOROS";
        }
        if (i == 2) {
            return "XIAOMI";
        }
        if (i != 3) {
            return i != 4 ? "null" : "OTHER";
        }
        return "VIVO";
    }

    public static /* synthetic */ String z(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "WAITING_WIFI";
        }
        if (i == 3) {
            return "STARTING";
        }
        if (i != 4) {
            return i != 5 ? "null" : "FAILED";
        }
        return "RUNNING";
    }
}
