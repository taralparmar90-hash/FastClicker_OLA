package x;

/* JADX INFO: loaded from: classes.dex */
public final class ek0 extends vf0 {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek0(int i) {
        super(9);
        this.g = i;
    }

    @Override // x.vf0, x.tj
    public final void b(vj vjVar) {
        int i;
        int i2 = this.g;
        switch (i2) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (vjVar.b()) {
                    char cA = vjVar.a();
                    vjVar.d++;
                    t(cA, sb);
                    int i3 = 3;
                    if (sb.length() % 3 == 0) {
                        vf0.H(vjVar, sb);
                        int i4 = vjVar.d;
                        switch (i2) {
                            case 0:
                                i = 2;
                                break;
                            default:
                                i = 3;
                                break;
                        }
                        int iX0 = oo0.x0(i4, i, vjVar.a);
                        switch (i2) {
                            case 0:
                                i3 = 2;
                                break;
                        }
                        if (iX0 != i3) {
                            vjVar.e = 0;
                            z(vjVar, sb);
                            break;
                        }
                    }
                }
                z(vjVar, sb);
                break;
            default:
                super.b(vjVar);
                break;
        }
    }

    @Override // x.vf0
    public final int t(char c, StringBuilder sb) {
        int i;
        int i2;
        int i3;
        switch (this.g) {
            case 0:
                if (c == ' ') {
                    sb.append((char) 3);
                } else {
                    if (c >= '0' && c <= '9') {
                        i2 = c - ',';
                    } else {
                        if (c < 'a' || c > 'z') {
                            if (c < ' ') {
                                sb.append((char) 0);
                            } else {
                                if (c <= '/') {
                                    sb.append((char) 1);
                                    i = c - '!';
                                } else if (c <= '@') {
                                    sb.append((char) 1);
                                    i = c - '+';
                                } else if (c >= '[' && c <= '_') {
                                    sb.append((char) 1);
                                    i = c - 'E';
                                } else {
                                    if (c == '`') {
                                        sb.append((char) 2);
                                        sb.append((char) 0);
                                        return 2;
                                    }
                                    if (c <= 'Z') {
                                        sb.append((char) 2);
                                        i = c - '@';
                                    } else {
                                        if (c > 127) {
                                            sb.append("\u0001\u001e");
                                            return 2 + t((char) (c - 128), sb);
                                        }
                                        sb.append((char) 2);
                                        i = c - '`';
                                    }
                                }
                                c = (char) i;
                            }
                            sb.append(c);
                            return 2;
                        }
                        i2 = c - 'S';
                    }
                    sb.append((char) i2);
                }
                return 1;
            default:
                if (c == '\r') {
                    sb.append((char) 0);
                } else if (c == ' ') {
                    sb.append((char) 3);
                } else if (c == '*') {
                    sb.append((char) 1);
                } else if (c != '>') {
                    if (c >= '0' && c <= '9') {
                        i3 = c - ',';
                    } else {
                        if (c < 'A' || c > 'Z') {
                            oo0.Y(c);
                            throw null;
                        }
                        i3 = c - '3';
                    }
                    sb.append((char) i3);
                } else {
                    sb.append((char) 2);
                }
                return 1;
        }
    }

    @Override // x.vf0
    public final int x() {
        switch (this.g) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // x.vf0
    public final void z(vj vjVar, StringBuilder sb) {
        switch (this.g) {
            case 1:
                StringBuilder sb2 = vjVar.c;
                vjVar.c(sb2.length());
                int length = vjVar.f.b - sb2.length();
                vjVar.d -= sb.length();
                String str = vjVar.a;
                if ((str.length() - vjVar.g) - vjVar.d > 1 || length > 1 || (str.length() - vjVar.g) - vjVar.d != length) {
                    vjVar.d((char) 254);
                }
                if (vjVar.e < 0) {
                    vjVar.e = 0;
                }
                break;
            default:
                super.z(vjVar, sb);
                break;
        }
    }
}
