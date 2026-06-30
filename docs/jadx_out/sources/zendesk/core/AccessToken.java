package zendesk.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
class AccessToken {
    private String accessToken;

    @SerializedName("user_id")
    private String userId;

    AccessToken() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        String str = this.accessToken;
        if (str == null ? accessToken.accessToken != null : !str.equals(accessToken.accessToken)) {
            return false;
        }
        String str2 = this.userId;
        String str3 = accessToken.userId;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    String getAccessToken() {
        return this.accessToken;
    }

    public String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.userId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    AccessToken(String str, String str2) {
        this.accessToken = str;
        this.userId = str2;
    }
}
