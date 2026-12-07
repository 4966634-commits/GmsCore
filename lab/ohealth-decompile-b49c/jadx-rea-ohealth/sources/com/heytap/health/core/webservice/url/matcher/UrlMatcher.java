package com.heytap.health.core.webservice.url.matcher;

import android.text.TextUtils;
import com.oplus.aiunit.vision.f2b;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class UrlMatcher implements IMatcher {
    private final String TAG;
    private List<UrlNode> mUrlNodeList;

    public final class UrlNode {
        public String nodeValue;
        public List<UrlNode> subNodeList = new ArrayList();

        public UrlNode(String str) {
            this.nodeValue = str;
        }
    }

    public UrlMatcher(List<String> list) {
        String simpleName = UrlMatcher.class.getSimpleName();
        this.TAG = simpleName;
        this.mUrlNodeList = new ArrayList();
        f2b.c(simpleName, "UrlMatcher");
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                URL url = new URL(it.next());
                addUrl(url.getProtocol(), url.getHost());
            } catch (MalformedURLException e) {
                f2b.g(this.TAG, e.getMessage());
            }
        }
    }

    private void addUrl(String... strArr) {
        boolean z;
        f2b.c(this.TAG, "addUrl");
        List<UrlNode> list = this.mUrlNodeList;
        for (int i = 0; i < strArr.length; i++) {
            f2b.c(this.TAG, "urlSeg: " + strArr[i]);
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    z = false;
                    break;
                }
                UrlNode urlNode = list.get(i2);
                if (urlNode.nodeValue.equalsIgnoreCase(strArr[i])) {
                    list = urlNode.subNodeList;
                    z = true;
                    break;
                }
                i2++;
            }
            if (!z) {
                UrlNode urlNode2 = new UrlNode(strArr[i]);
                list.add(urlNode2);
                list = urlNode2.subNodeList;
            }
        }
    }

    private boolean match(String... strArr) {
        f2b.c(this.TAG, "match");
        List<UrlNode> list = this.mUrlNodeList;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= strArr.length) {
                return true;
            }
            f2b.c(this.TAG, "match---urlSeg: " + strArr[i]);
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    z = false;
                    break;
                }
                UrlNode urlNode = list.get(i2);
                if (urlNode.nodeValue.equalsIgnoreCase(strArr[i])) {
                    list = urlNode.subNodeList;
                    break;
                }
                i2++;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }

    @Override // com.heytap.health.core.webservice.url.matcher.IMatcher
    public boolean match(String str) {
        f2b.c(this.TAG, "match---url: " + str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            URL url = new URL(str);
            return match(url.getProtocol(), url.getHost());
        } catch (MalformedURLException e) {
            f2b.c(this.TAG, "url: " + str + " is invalid!!!");
            f2b.g(this.TAG, e.getMessage());
            return false;
        }
    }
}
