package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ParcelFileDescriptor f1040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f1042d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1043e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f1044f;

    BitmapTeleporter(int i7, ParcelFileDescriptor parcelFileDescriptor, int i8) {
        this.f1039a = i7;
        this.f1040b = parcelFileDescriptor;
        this.f1041c = i8;
    }

    private static void A(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e8) {
            Log.w("BitmapTeleporter", "Could not close stream", e8);
        }
    }

    private final FileOutputStream B() {
        File file = this.f1044f;
        if (file == null) {
            throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
        }
        try {
            File fileCreateTempFile = File.createTempFile("teleporter", ".tmp", file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                this.f1040b = ParcelFileDescriptor.open(fileCreateTempFile, 268435456);
                fileCreateTempFile.delete();
                return fileOutputStream;
            } catch (FileNotFoundException unused) {
                throw new IllegalStateException("Temporary file is somehow already deleted");
            }
        } catch (IOException e8) {
            throw new IllegalStateException("Could not create temporary file", e8);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        if (this.f1040b == null) {
            Bitmap bitmap = this.f1042d;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(B()));
            try {
                try {
                    dataOutputStream.writeInt(bArrArray.length);
                    dataOutputStream.writeInt(bitmap.getWidth());
                    dataOutputStream.writeInt(bitmap.getHeight());
                    dataOutputStream.writeUTF(bitmap.getConfig().toString());
                    dataOutputStream.write(bArrArray);
                } catch (IOException e8) {
                    throw new IllegalStateException("Could not write into unlinked file", e8);
                }
            } finally {
                A(dataOutputStream);
            }
        }
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1039a);
        v1.b.q(parcel, 2, this.f1040b, i7 | 1, false);
        v1.b.k(parcel, 3, this.f1041c);
        v1.b.b(parcel, iA);
        this.f1040b = null;
    }
}
