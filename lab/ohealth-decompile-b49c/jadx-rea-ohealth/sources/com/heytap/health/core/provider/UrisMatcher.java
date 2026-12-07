package com.heytap.health.core.provider;

import android.content.UriMatcher;
import android.net.Uri;
import com.oplus.aiunit.vision.bwa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class UrisMatcher extends UriMatcher {
    private Map<Integer, List<Uri>> uriMatchMap;

    public UrisMatcher(int i) {
        super(i);
        this.uriMatchMap = new HashMap();
    }

    @Override // android.content.UriMatcher
    public void addURI(String str, String str2, int i) {
        super.addURI(str, str2, i);
        Uri uri = Uri.parse("content://" + str + "/" + str2);
        List<Uri> arrayList = this.uriMatchMap.get(Integer.valueOf(i));
        if (bwa.a(arrayList)) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(uri)) {
            arrayList.add(uri);
        }
        this.uriMatchMap.put(Integer.valueOf(i), arrayList);
    }

    public List<Uri> getUriListByCode(int i) {
        return this.uriMatchMap.get(Integer.valueOf(i));
    }
}
