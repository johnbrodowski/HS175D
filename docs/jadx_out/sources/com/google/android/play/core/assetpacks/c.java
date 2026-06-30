package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static c a(Bundle bundle, m1 m1Var, w2 w2Var) {
        return b(bundle, m1Var, w2Var, new e0() { // from class: com.google.android.play.core.assetpacks.f0
            @Override // com.google.android.play.core.assetpacks.e0
            public final int a(int i7, String str) {
                return i7;
            }
        });
    }

    public static c b(Bundle bundle, m1 m1Var, w2 w2Var, e0 e0Var) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        HashMap map = new HashMap();
        int size = stringArrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            String str = stringArrayList.get(i7);
            map.put(str, AssetPackState.c(bundle, str, m1Var, w2Var, e0Var));
        }
        return new n0(bundle.getLong("total_bytes_to_download"), map);
    }

    public abstract Map c();

    public abstract long d();
}
