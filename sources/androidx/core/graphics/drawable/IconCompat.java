package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.fastclicker.link.core.LinkWire;
import java.lang.reflect.InvocationTargetException;
import x.ig;
import x.m00;
import x.n9;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;
    public Object b;
    public String j;
    public int a = -1;
    public byte[] c = null;
    public Parcelable d = null;
    public int e = 0;
    public int f = 0;
    public ColorStateList g = null;
    public PorterDuff.Mode h = k;
    public String i = null;

    public static Bitmap a(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = k;
        iconCompat.i = null;
        iconCompat.a = 2;
        iconCompat.e = i;
        iconCompat.b = "";
        iconCompat.j = "";
        return iconCompat;
    }

    public final int c() {
        int i = this.a;
        if (i != -1) {
            if (i == 2) {
                return this.e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i2 = Build.VERSION.SDK_INT;
        Object obj = this.b;
        if (i2 >= 28) {
            return ig.b(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return 0;
        }
    }

    public final Uri d() {
        int i = this.a;
        if (i == -1) {
            int i2 = Build.VERSION.SDK_INT;
            Object obj = this.b;
            if (i2 >= 28) {
                return ig.k(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public final Icon e() {
        Bitmap bitmapA;
        String strC;
        Icon iconCreateWithResource;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        int i = Build.VERSION.SDK_INT;
        int i2 = this.a;
        switch (i2) {
            case -1:
                return (Icon) this.b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                bitmapA = (Bitmap) this.b;
                iconCreateWithResource = Icon.createWithBitmap(bitmapA);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 2:
                if (i2 == -1) {
                    Object obj = this.b;
                    if (i >= 28) {
                        strC = ig.c(obj);
                    } else {
                        strC = null;
                        try {
                            strC = (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        }
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str = this.j;
                    strC = (str == null || TextUtils.isEmpty(str)) ? ((String) this.b).split(":", -1)[0] : this.j;
                }
                iconCreateWithResource = Icon.createWithResource(strC, this.e);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case LinkWire.F_EXIT /* 3 */:
                iconCreateWithResource = Icon.createWithData((byte[]) this.b, this.e, this.f);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case LinkWire.F_ERROR /* 4 */:
                iconCreateWithResource = Icon.createWithContentUri((String) this.b);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                if (i >= 26) {
                    iconCreateWithResource = m00.b((Bitmap) this.b);
                } else {
                    bitmapA = a((Bitmap) this.b, false);
                    iconCreateWithResource = Icon.createWithBitmap(bitmapA);
                }
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case LinkWire.F_DESTROY /* 6 */:
                if (i < 30) {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + d());
                }
                iconCreateWithResource = n9.a(d());
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode != k) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
        }
    }

    public final String toString() {
        String str;
        int height;
        if (this.a == -1) {
            return String.valueOf(this.b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case LinkWire.F_EXIT /* 3 */:
                str = "DATA";
                break;
            case LinkWire.F_ERROR /* 4 */:
                str = "URI";
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case LinkWire.F_DESTROY /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.a) {
            case 1:
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case LinkWire.F_EXIT /* 3 */:
                sb.append(" len=");
                sb.append(this.e);
                if (this.f != 0) {
                    sb.append(" off=");
                    height = this.f;
                    sb.append(height);
                }
                break;
            case LinkWire.F_ERROR /* 4 */:
            case LinkWire.F_DESTROY /* 6 */:
                sb.append(" uri=");
                sb.append(this.b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.h != k) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }
}
