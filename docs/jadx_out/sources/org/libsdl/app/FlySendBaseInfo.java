package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendBaseInfo {
    int Gohomehigh;
    int Limdistance;
    int Limhigh;
    int MagDec;
    String Name;
    int Resolution;
    int TransDist;
    int UseMagDec;
    int Weight;
    private int length = 16;
    private int length2 = 10;
    private int length3 = 11;
    private int lengthXL = 12;
    private byte[] data = new byte[16];
    private byte[] data2 = new byte[10];
    private byte[] data3 = new byte[11];
    private byte[] dataXL = new byte[12];

    public byte[] getData() {
        return this.data;
    }

    public byte[] getData2() {
        return this.data2;
    }

    public byte[] getData3() {
        return this.data3;
    }

    public byte[] getDataXL() {
        return this.dataXL;
    }

    public int getGohomehigh() {
        return this.Gohomehigh;
    }

    public int getLength() {
        return this.length;
    }

    public int getLength2() {
        return this.length2;
    }

    public int getLengthXL() {
        return this.lengthXL;
    }

    public int getLimdistance() {
        return this.Limdistance;
    }

    public int getLimhigh() {
        return this.Limhigh;
    }

    public int getMagDec() {
        return this.MagDec;
    }

    public String getName() {
        return this.Name;
    }

    public int getResolution() {
        return this.Resolution;
    }

    public int getTransDist() {
        return this.TransDist;
    }

    public int getUseMagDec() {
        return this.UseMagDec;
    }

    public int getWeight() {
        return this.Weight;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setData2(byte[] bArr) {
        this.data2 = bArr;
    }

    public void setData3(byte[] bArr) {
        this.data3 = bArr;
    }

    public void setDataXL(byte[] bArr) {
        this.dataXL = bArr;
    }

    public void setGohomehigh(int i7) {
        this.Gohomehigh = i7;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public void setLength2(int i7) {
        this.length2 = i7;
    }

    public void setLengthXL(int i7) {
        this.lengthXL = i7;
    }

    public void setLimdistance(int i7) {
        this.Limdistance = i7;
    }

    public void setLimhigh(int i7) {
        this.Limhigh = i7;
    }

    public void setMagDec(int i7) {
        this.MagDec = i7;
    }

    public void setName(String str) {
        this.Name = str;
    }

    public void setResolution(int i7) {
        this.Resolution = i7;
    }

    public void setTransDist(int i7) {
        this.TransDist = i7;
    }

    public void setUseMagDec(int i7) {
        this.UseMagDec = i7;
    }

    public void setWeight(int i7) {
        this.Weight = i7;
    }

    public String toString() {
        return "FlySendBaseInfo{Name='" + this.Name + "', Weight=" + this.Weight + ", TransDist=" + this.TransDist + ", Resolution=" + this.Resolution + ", MagDec=" + this.MagDec + ", Limhigh=" + this.Limhigh + ", Limdistance=" + this.Limdistance + ", UseMagDec=" + this.UseMagDec + ", Gohomehigh=" + this.Gohomehigh + ", data=" + Arrays.toString(this.data) + ", data2=" + Arrays.toString(this.data2) + ", dataXL=" + Arrays.toString(this.dataXL) + ", length=" + this.length + ", length2=" + this.length2 + ", lengthXL=" + this.lengthXL + '}';
    }
}
