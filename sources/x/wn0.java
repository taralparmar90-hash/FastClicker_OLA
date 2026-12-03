package x;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class wn0 {
    public static final byte[] a;
    public static final zp b = vf0.B(new String[0]);
    public static final pb0 c;
    public static final TimeZone d;
    public static final sa0 e;
    public static final String f;

    static {
        int i;
        int iCompareTo;
        byte[] bArr = new byte[0];
        a = bArr;
        k9 k9Var = new k9();
        k9Var.K(bArr);
        long j = 0;
        c = new pb0(j, k9Var);
        if ((j | j) < 0 || j > j || j - j < j) {
            throw new ArrayIndexOutOfBoundsException();
        }
        p9 p9Var = p9.i;
        p9[] p9VarArr = {li.e("efbbbf"), li.e("feff"), li.e("fffe"), li.e("0000ffff"), li.e("ffff0000")};
        ArrayList arrayList = new ArrayList(new w6(p9VarArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            p9 p9Var2 = p9VarArr[i2];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        Object[] objArrCopyOf = Arrays.copyOf(numArr, numArr.length);
        yn0.m(objArrCopyOf, "elements");
        ArrayList arrayList3 = objArrCopyOf.length == 0 ? new ArrayList() : new ArrayList(new w6(objArrCopyOf, true));
        int i3 = 0;
        int i4 = 0;
        while (i3 < 5) {
            p9 p9Var3 = p9VarArr[i3];
            int i5 = i4 + 1;
            int size = arrayList.size();
            int size2 = arrayList.size();
            if (size < 0) {
                throw new IllegalArgumentException(th0.g("fromIndex (0) is greater than toIndex (", size, ")."));
            }
            if (size > size2) {
                throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
            }
            int i6 = size - 1;
            int i7 = 0;
            while (true) {
                if (i7 > i6) {
                    i = -(i7 + 1);
                    break;
                }
                i = (i7 + i6) >>> 1;
                Comparable comparable = (Comparable) arrayList.get(i);
                if (comparable == p9Var3) {
                    iCompareTo = 0;
                } else if (comparable == null) {
                    iCompareTo = -1;
                } else {
                    iCompareTo = p9Var3 == null ? 1 : comparable.compareTo(p9Var3);
                }
                if (iCompareTo < 0) {
                    i7 = i + 1;
                } else if (iCompareTo <= 0) {
                    break;
                } else {
                    i6 = i - 1;
                }
            }
            arrayList3.set(i, Integer.valueOf(i4));
            i3++;
            i4 = i5;
        }
        if (((p9) arrayList.get(0)).c() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        int i8 = 0;
        while (i8 < arrayList.size()) {
            p9 p9Var4 = (p9) arrayList.get(i8);
            int i9 = i8 + 1;
            int i10 = i9;
            while (i10 < arrayList.size()) {
                p9 p9Var5 = (p9) arrayList.get(i10);
                p9Var5.getClass();
                yn0.m(p9Var4, "prefix");
                if (!p9Var5.h(p9Var4, p9Var4.c())) {
                    break;
                }
                if (p9Var5.c() == p9Var4.c()) {
                    throw new IllegalArgumentException(("duplicate option: " + p9Var5).toString());
                }
                if (((Number) arrayList3.get(i10)).intValue() > ((Number) arrayList3.get(i8)).intValue()) {
                    arrayList.remove(i10);
                    arrayList3.remove(i10);
                } else {
                    i10++;
                }
            }
            i8 = i9;
        }
        k9 k9Var2 = new k9();
        li.d(0L, k9Var2, 0, arrayList, 0, arrayList.size(), arrayList3);
        int[] iArr = new int[(int) (k9Var2.g / ((long) 4))];
        int i11 = 0;
        while (!k9Var2.w()) {
            iArr[i11] = k9Var2.q();
            i11++;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(p9VarArr, 5);
        yn0.l(objArrCopyOf2, "copyOf(this, size)");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        yn0.j(timeZone);
        d = timeZone;
        e = new sa0();
        String strF0 = wi0.f0("okhttp3.", u00.class.getName());
        if (strF0.endsWith("Client")) {
            strF0 = strF0.substring(0, strF0.length() - "Client".length());
            yn0.l(strF0, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        f = strF0;
    }

    public static final boolean a(pr prVar, pr prVar2) {
        yn0.m(prVar, "<this>");
        yn0.m(prVar2, "other");
        return yn0.d(prVar.d, prVar2.d) && prVar.e == prVar2.e && yn0.d(prVar.a, prVar2.a);
    }

    public static final void b(Closeable closeable) {
        yn0.m(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void c(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!yn0.d(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int d(String str, char c2, int i, int i2) {
        yn0.m(str, "<this>");
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int e(String str, String str2, int i, int i2) {
        yn0.m(str, "<this>");
        while (i < i2) {
            if (wi0.S(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int f(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return d(str, c2, i, i2);
    }

    public static final boolean g(vh0 vh0Var, TimeUnit timeUnit) {
        yn0.m(vh0Var, "<this>");
        yn0.m(timeUnit, "timeUnit");
        try {
            return s(vh0Var, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String h(String str, Object... objArr) {
        yn0.m(str, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        yn0.l(str2, "format(locale, format, *args)");
        return str2;
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        yn0.m(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                i iVar = new i(strArr2);
                while (iVar.hasNext()) {
                    if (comparator.compare(str, (String) iVar.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(ob0 ob0Var) {
        String strA = ob0Var.k.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        List listAsList;
        yn0.m(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        yn0.m(objArrCopyOf, "elements");
        if (objArrCopyOf.length > 0) {
            listAsList = Arrays.asList(objArrCopyOf);
            yn0.l(listAsList, "asList(this)");
        } else {
            listAsList = qj.f;
        }
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        yn0.l(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (yn0.q(cCharAt, 31) <= 0 || yn0.q(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(String str, int i, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        yn0.m(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        yn0.m(str, "name");
        return wi0.V(str, "Authorization") || wi0.V(str, "Cookie") || wi0.V(str, "Proxy-Authorization") || wi0.V(str, "Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final int r(m9 m9Var) {
        yn0.m(m9Var, "<this>");
        return (m9Var.A() & 255) | ((m9Var.A() & 255) << 16) | ((m9Var.A() & 255) << 8);
    }

    public static final boolean s(vh0 vh0Var, int i, TimeUnit timeUnit) {
        yn0.m(vh0Var, "<this>");
        yn0.m(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = vh0Var.c().e() ? vh0Var.c().c() - jNanoTime : Long.MAX_VALUE;
        vh0Var.c().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            k9 k9Var = new k9();
            while (vh0Var.x(k9Var, 8192L) != -1) {
                k9Var.k(k9Var.g);
            }
            tk0 tk0VarC = vh0Var.c();
            if (jC == Long.MAX_VALUE) {
                tk0VarC.a();
            } else {
                tk0VarC.d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            tk0 tk0VarC2 = vh0Var.c();
            if (jC == Long.MAX_VALUE) {
                tk0VarC2.a();
            } else {
                tk0VarC2.d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            tk0 tk0VarC3 = vh0Var.c();
            if (jC == Long.MAX_VALUE) {
                tk0VarC3.a();
            } else {
                tk0VarC3.d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final zp t(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wp wpVar = (wp) it.next();
            String strJ = wpVar.a.j();
            String strJ2 = wpVar.b.j();
            arrayList.add(strJ);
            arrayList.add(wi0.o0(strJ2).toString());
        }
        return new zp((String[]) arrayList.toArray(new String[0]));
    }

    public static final String u(pr prVar, boolean z) {
        yn0.m(prVar, "<this>");
        String str = prVar.d;
        if (wi0.T(str, ":")) {
            str = "[" + str + ']';
        }
        int i = prVar.e;
        if (!z) {
            char[] cArr = pr.j;
            if (i == vf0.o(prVar.a)) {
                return str;
            }
        }
        return str + ':' + i;
    }

    public static final List v(List list) {
        yn0.m(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        yn0.l(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int w(String str, int i) {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public static final String x(String str, int i, int i2) {
        int iM = m(str, i, i2);
        String strSubstring = str.substring(iM, n(str, iM, i2));
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
