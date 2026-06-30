package org.libsdl.app;

import com.hy.syma.network.NetConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class MusicInfo implements Serializable {
    private String UUID;
    private String album;
    private String author;
    private int basicType;
    private int bitrate;
    private long duration;
    private String filePath;
    private int hot;
    private int id;
    private int listType;
    private String name;
    private int quality;
    private String thumbPath;

    public String getAlbum() {
        return this.album;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getBasicType() {
        return this.basicType;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getFilePath() {
        return NetConstant.HOST_URL + this.filePath;
    }

    public int getHot() {
        return this.hot;
    }

    public int getId() {
        return this.id;
    }

    public int getListType() {
        return this.listType;
    }

    public String getName() {
        return this.name;
    }

    public int getQuality() {
        return this.quality;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public String getUUID() {
        return this.UUID;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setBasicType(int i7) {
        this.basicType = i7;
    }

    public void setBitrate(int i7) {
        this.bitrate = i7;
    }

    public void setDuration(long j7) {
        this.duration = j7;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setHot(int i7) {
        this.hot = i7;
    }

    public void setId(int i7) {
        this.id = i7;
    }

    public void setListType(int i7) {
        this.listType = i7;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setQuality(int i7) {
        this.quality = i7;
    }

    public void setThumbPath(String str) {
        this.thumbPath = str;
    }

    public void setUUID(String str) {
        this.UUID = str;
    }

    public String toString() {
        return "MusicInfo{id=" + this.id + ", name='" + this.name + "', author='" + this.author + "', album='" + this.album + "', thumbPath='" + this.thumbPath + "', filePath='" + this.filePath + "', duration=" + this.duration + ", hot=" + this.hot + ", quality=" + this.quality + ", bitrate=" + this.bitrate + ", basicType=" + this.basicType + ", listType=" + this.listType + ", UUID='" + this.UUID + "'}";
    }
}
