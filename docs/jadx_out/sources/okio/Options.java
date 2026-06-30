package okio;

import java.io.IOException;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes.dex */
public final class Options extends h6.b implements RandomAccess {
    public static final Companion Companion = new Companion(null);
    private final ByteString[] byteStrings;
    private final int[] trie;

    public static final class Companion {
        private Companion() {
        }

        private final void buildTrieRecursive(long j7, Buffer buffer, int i7, List<? extends ByteString> list, int i8, int i9, List<Integer> list2) throws IOException {
            int i10;
            int i11;
            int i12;
            int i13;
            Buffer buffer2;
            int i14 = i7;
            if (!(i8 < i9)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i15 = i8; i15 < i9; i15++) {
                if (!(list.get(i15).size() >= i14)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = list.get(i8);
            ByteString byteString2 = list.get(i9 - 1);
            int i16 = -1;
            if (i14 == byteString.size()) {
                int iIntValue = list2.get(i8).intValue();
                int i17 = i8 + 1;
                ByteString byteString3 = list.get(i17);
                i10 = i17;
                i11 = iIntValue;
                byteString = byteString3;
            } else {
                i10 = i8;
                i11 = -1;
            }
            if (byteString.getByte(i14) == byteString2.getByte(i14)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i18 = 0;
                for (int i19 = i14; i19 < iMin && byteString.getByte(i19) == byteString2.getByte(i19); i19++) {
                    i18++;
                }
                long intCount = j7 + getIntCount(buffer) + ((long) 2) + ((long) i18) + 1;
                buffer.writeInt(-i18);
                buffer.writeInt(i11);
                int i20 = i14 + i18;
                while (i14 < i20) {
                    buffer.writeInt(byteString.getByte(i14) & 255);
                    i14++;
                }
                if (i10 + 1 == i9) {
                    if (!(i20 == list.get(i10).size())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    buffer.writeInt(list2.get(i10).intValue());
                    return;
                } else {
                    Buffer buffer3 = new Buffer();
                    buffer.writeInt(((int) (getIntCount(buffer3) + intCount)) * (-1));
                    buildTrieRecursive(intCount, buffer3, i20, list, i10, i9, list2);
                    buffer.writeAll(buffer3);
                    return;
                }
            }
            int i21 = 1;
            for (int i22 = i10 + 1; i22 < i9; i22++) {
                if (list.get(i22 - 1).getByte(i14) != list.get(i22).getByte(i14)) {
                    i21++;
                }
            }
            long intCount2 = j7 + getIntCount(buffer) + ((long) 2) + ((long) (i21 * 2));
            buffer.writeInt(i21);
            buffer.writeInt(i11);
            for (int i23 = i10; i23 < i9; i23++) {
                byte b8 = list.get(i23).getByte(i14);
                if (i23 == i10 || b8 != list.get(i23 - 1).getByte(i14)) {
                    buffer.writeInt(b8 & 255);
                }
            }
            Buffer buffer4 = new Buffer();
            while (i10 < i9) {
                byte b9 = list.get(i10).getByte(i14);
                int i24 = i10 + 1;
                int i25 = i24;
                while (true) {
                    if (i25 >= i9) {
                        i12 = i9;
                        break;
                    } else {
                        if (b9 != list.get(i25).getByte(i14)) {
                            i12 = i25;
                            break;
                        }
                        i25++;
                    }
                }
                if (i24 == i12 && i14 + 1 == list.get(i10).size()) {
                    buffer.writeInt(list2.get(i10).intValue());
                    i13 = i12;
                    buffer2 = buffer4;
                } else {
                    buffer.writeInt(((int) (intCount2 + getIntCount(buffer4))) * i16);
                    i13 = i12;
                    buffer2 = buffer4;
                    buildTrieRecursive(intCount2, buffer4, i14 + 1, list, i10, i12, list2);
                }
                buffer4 = buffer2;
                i10 = i13;
                i16 = -1;
            }
            buffer.writeAll(buffer4);
        }

        static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j7, Buffer buffer, int i7, List list, int i8, int i9, List list2, int i10, Object obj) throws IOException {
            companion.buildTrieRecursive((i10 & 1) != 0 ? 0L : j7, buffer, (i10 & 4) != 0 ? 0 : i7, list, (i10 & 16) != 0 ? 0 : i8, (i10 & 32) != 0 ? list.size() : i9, list2);
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / ((long) 4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final okio.Options of(okio.ByteString... r17) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 320
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Options.Companion.of(okio.ByteString[]):okio.Options");
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, g gVar) {
        this(byteStringArr, iArr);
    }

    public static final Options of(ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    @Override // h6.a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return contains((ByteString) obj);
        }
        return false;
    }

    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    @Override // h6.a
    public int getSize() {
        return this.byteStrings.length;
    }

    public final int[] getTrie$okio() {
        return this.trie;
    }

    @Override // h6.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // h6.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains((Object) byteString);
    }

    @Override // h6.b, java.util.List
    public ByteString get(int i7) {
        return this.byteStrings[i7];
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf((Object) byteString);
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf((Object) byteString);
    }
}
