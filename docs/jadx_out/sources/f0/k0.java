package f0;

import f0.o;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7910a = true;

    @Override // f0.c
    public o a(m.a aVar) {
        try {
            return d(aVar.l(8192));
        } catch (Exception e8) {
            throw new z("Error parsing file: " + aVar, e8);
        }
    }

    public o b(DataInputStream dataInputStream) {
        try {
            return c(dataInputStream, dataInputStream.readByte());
        } finally {
            e0.a(dataInputStream);
        }
    }

    protected o c(DataInputStream dataInputStream, byte b8) {
        if (b8 == 91) {
            return e(dataInputStream);
        }
        if (b8 == 123) {
            return g(dataInputStream);
        }
        if (b8 == 90) {
            return new o(o.c.nullValue);
        }
        if (b8 == 84) {
            return new o(true);
        }
        if (b8 == 70) {
            return new o(false);
        }
        if (b8 == 66) {
            return new o(m(dataInputStream));
        }
        if (b8 == 85) {
            return new o(m(dataInputStream));
        }
        if (b8 == 105) {
            return new o(this.f7910a ? dataInputStream.readShort() : dataInputStream.readByte());
        }
        if (b8 == 73) {
            return new o(this.f7910a ? dataInputStream.readInt() : dataInputStream.readShort());
        }
        if (b8 == 108) {
            return new o(dataInputStream.readInt());
        }
        if (b8 == 76) {
            return new o(dataInputStream.readLong());
        }
        if (b8 == 100) {
            return new o(dataInputStream.readFloat());
        }
        if (b8 == 68) {
            return new o(dataInputStream.readDouble());
        }
        if (b8 == 115 || b8 == 83) {
            return new o(j(dataInputStream, b8));
        }
        if (b8 == 97 || b8 == 65) {
            return f(dataInputStream, b8);
        }
        if (b8 == 67) {
            return new o(dataInputStream.readChar());
        }
        throw new j("Unrecognized data type");
    }

    public o d(InputStream inputStream) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            try {
                dataInputStream = new DataInputStream(inputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e8) {
            e = e8;
        }
        try {
            o oVarB = b(dataInputStream);
            e0.a(dataInputStream);
            return oVarB;
        } catch (IOException e9) {
            e = e9;
            throw new z(e);
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            e0.a(dataInputStream2);
            throw th;
        }
    }

    protected o e(DataInputStream dataInputStream) throws IOException {
        byte b8;
        o oVar = new o(o.c.array);
        byte b9 = dataInputStream.readByte();
        if (b9 == 36) {
            b8 = dataInputStream.readByte();
            b9 = dataInputStream.readByte();
        } else {
            b8 = 0;
        }
        long jI = -1;
        if (b9 == 35) {
            jI = i(dataInputStream, false, -1L);
            if (jI < 0) {
                throw new j("Unrecognized data type");
            }
            if (jI == 0) {
                return oVar;
            }
            b9 = b8 == 0 ? dataInputStream.readByte() : b8;
        }
        o oVar2 = null;
        long j7 = 0;
        while (dataInputStream.available() > 0 && b9 != 93) {
            o oVarC = c(dataInputStream, b9);
            oVarC.f7953g = oVar;
            if (oVar2 != null) {
                oVarC.f7955i = oVar2;
                oVar2.f7954h = oVarC;
                oVar.f7956j++;
            } else {
                oVar.f7952f = oVarC;
                oVar.f7956j = 1;
            }
            if (jI > 0) {
                j7++;
                if (j7 >= jI) {
                    break;
                }
            }
            oVar2 = oVarC;
            b9 = b8 == 0 ? dataInputStream.readByte() : b8;
        }
        return oVar;
    }

    protected o f(DataInputStream dataInputStream, byte b8) throws IOException {
        byte b9 = dataInputStream.readByte();
        long jN = b8 == 65 ? n(dataInputStream) : m(dataInputStream);
        o oVar = new o(o.c.array);
        o oVar2 = null;
        long j7 = 0;
        while (j7 < jN) {
            o oVarC = c(dataInputStream, b9);
            oVarC.f7953g = oVar;
            if (oVar2 != null) {
                oVar2.f7954h = oVarC;
                oVar.f7956j++;
            } else {
                oVar.f7952f = oVarC;
                oVar.f7956j = 1;
            }
            j7++;
            oVar2 = oVarC;
        }
        return oVar;
    }

    protected o g(DataInputStream dataInputStream) throws IOException {
        byte b8;
        o oVar = new o(o.c.object);
        byte b9 = dataInputStream.readByte();
        if (b9 == 36) {
            b8 = dataInputStream.readByte();
            b9 = dataInputStream.readByte();
        } else {
            b8 = 0;
        }
        long jI = -1;
        if (b9 == 35) {
            jI = i(dataInputStream, false, -1L);
            if (jI < 0) {
                throw new j("Unrecognized data type");
            }
            if (jI == 0) {
                return oVar;
            }
            b9 = dataInputStream.readByte();
        }
        o oVar2 = null;
        long j7 = 0;
        while (dataInputStream.available() > 0 && b9 != 125) {
            String strK = k(dataInputStream, true, b9);
            o oVarC = c(dataInputStream, b8 == 0 ? dataInputStream.readByte() : b8);
            oVarC.P(strK);
            oVarC.f7953g = oVar;
            if (oVar2 != null) {
                oVarC.f7955i = oVar2;
                oVar2.f7954h = oVarC;
                oVar.f7956j++;
            } else {
                oVar.f7952f = oVarC;
                oVar.f7956j = 1;
            }
            if (jI > 0) {
                j7++;
                if (j7 >= jI) {
                    break;
                }
            }
            b9 = dataInputStream.readByte();
            oVar2 = oVarC;
        }
        return oVar;
    }

    protected long h(DataInputStream dataInputStream, byte b8, boolean z7, long j7) {
        return b8 == 105 ? m(dataInputStream) : b8 == 73 ? o(dataInputStream) : b8 == 108 ? n(dataInputStream) : b8 == 76 ? dataInputStream.readLong() : z7 ? (((long) (b8 & 255)) << 24) | (((long) (dataInputStream.readByte() & 255)) << 16) | (((long) (dataInputStream.readByte() & 255)) << 8) | ((long) (dataInputStream.readByte() & 255)) : j7;
    }

    protected long i(DataInputStream dataInputStream, boolean z7, long j7) {
        return h(dataInputStream, dataInputStream.readByte(), z7, j7);
    }

    protected String j(DataInputStream dataInputStream, byte b8) {
        return k(dataInputStream, false, b8);
    }

    protected String k(DataInputStream dataInputStream, boolean z7, byte b8) {
        long jH = -1;
        if (b8 == 83) {
            jH = i(dataInputStream, true, -1L);
        } else if (b8 == 115) {
            jH = m(dataInputStream);
        } else if (z7) {
            jH = h(dataInputStream, b8, false, -1L);
        }
        if (jH >= 0) {
            return jH > 0 ? l(dataInputStream, jH) : "";
        }
        throw new j("Unrecognized data type, string expected");
    }

    protected String l(DataInputStream dataInputStream, long j7) throws IOException {
        byte[] bArr = new byte[(int) j7];
        dataInputStream.readFully(bArr);
        return new String(bArr, "UTF-8");
    }

    protected short m(DataInputStream dataInputStream) {
        return (short) (dataInputStream.readByte() & 255);
    }

    protected long n(DataInputStream dataInputStream) {
        return dataInputStream.readInt();
    }

    protected int o(DataInputStream dataInputStream) {
        return dataInputStream.readShort() & 65535;
    }
}
