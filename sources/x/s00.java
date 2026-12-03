package x;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class s00 implements HostnameVerifier {
    public static final s00 a = new s00();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        qj qjVar = qj.f;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return qjVar;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && yn0.d(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return qjVar;
        }
    }

    public static boolean b(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(th0.g("endIndex < beginIndex: ", length2, " < 0").toString());
        }
        if (length2 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + length2 + " > " + str.length()).toString());
        }
        long j = 0;
        int i2 = 0;
        while (i2 < length2) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j++;
            } else {
                if (cCharAt < 2048) {
                    i = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i = 3;
                } else {
                    int i3 = i2 + 1;
                    char cCharAt2 = i3 < length2 ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j++;
                        i2 = i3;
                    } else {
                        j += (long) 4;
                        i2 += 2;
                    }
                }
                j += (long) i;
            }
            i2++;
        }
        return length == ((int) j);
    }

    public static boolean c(String str, X509Certificate x509Certificate) {
        int length;
        yn0.m(str, "host");
        byte[] bArr = wn0.a;
        sa0 sa0Var = wn0.e;
        sa0Var.getClass();
        if (sa0Var.f.matcher(str).matches()) {
            String strN = vt.N(str);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (yn0.d(strN, vt.N((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (b(str)) {
                Locale locale = Locale.US;
                yn0.l(locale, "US");
                str = str.toLowerCase(locale);
                yn0.l(str, "this as java.lang.String).toLowerCase(locale)");
            }
            List<String> listA2 = a(x509Certificate, 2);
            if (!listA2.isEmpty()) {
                for (String lowerCase : listA2) {
                    if (str.length() != 0 && !wi0.k0(str, ".", false) && !str.endsWith("..") && lowerCase != null && lowerCase.length() != 0 && !wi0.k0(lowerCase, ".", false) && !lowerCase.endsWith("..")) {
                        String strConcat = !str.endsWith(".") ? str.concat(".") : str;
                        if (!lowerCase.endsWith(".")) {
                            lowerCase = lowerCase.concat(".");
                        }
                        if (b(lowerCase)) {
                            Locale locale2 = Locale.US;
                            yn0.l(locale2, "US");
                            lowerCase = lowerCase.toLowerCase(locale2);
                            yn0.l(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (!wi0.T(lowerCase, "*")) {
                            if (yn0.d(strConcat, lowerCase)) {
                                return true;
                            }
                        } else if (wi0.k0(lowerCase, "*.", false) && wi0.Y(lowerCase, '*', 1, false, 4) == -1 && strConcat.length() >= lowerCase.length() && !yn0.d("*.", lowerCase)) {
                            String strSubstring = lowerCase.substring(1);
                            yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
                            if (strConcat.endsWith(strSubstring) && ((length = strConcat.length() - strSubstring.length()) <= 0 || wi0.c0(strConcat, '.', length - 1, 4) == -1)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        yn0.m(str, "host");
        yn0.m(sSLSession, "session");
        if (!b(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            yn0.k(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
