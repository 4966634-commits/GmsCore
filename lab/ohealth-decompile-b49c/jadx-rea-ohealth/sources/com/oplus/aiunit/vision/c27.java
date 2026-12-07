package com.oplus.aiunit.vision;

import android.media.MediaMetadata;
import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class c27 {
    public static final Map<String, Boolean> a;
    public static final Map<String, Boolean> b;

    static {
        ArrayMap arrayMap = new ArrayMap();
        a = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        b = arrayMap2;
        Boolean bool = Boolean.TRUE;
        arrayMap.put("com.duowan.kiwi", bool);
        arrayMap.put("tv.danmaku.bili", bool);
        arrayMap.put("com.bilibili.app.blue", bool);
        arrayMap.put("com.bilibili.app.in", bool);
        arrayMap.put("com.coloros.video", bool);
        arrayMap.put("com.coloros.yoli", bool);
        arrayMap.put("com.heytap.yoli", bool);
        arrayMap.put("com.android.chrome", bool);
        arrayMap.put("com.opera.browser", bool);
        arrayMap.put("com.smile.gifmaker", bool);
        arrayMap.put("com.kuaishou.nebula", bool);
        arrayMap.put("jp.naver.line.android", bool);
        arrayMap2.put("com.android.chrome", bool);
        arrayMap2.put("com.spotify.music", bool);
        arrayMap2.put("com.google.android.apps.youtube.music", bool);
        arrayMap2.put("com.google.android.youtube", bool);
        arrayMap2.put("com.google.android.googlequicksearchbox", bool);
        arrayMap2.put("com.amazon.mp3", bool);
        arrayMap2.put("com.skysoft.kkbox.android", bool);
        arrayMap2.put("com.zhiliaoapp.musically", bool);
        arrayMap2.put("com.pandora.android", bool);
        arrayMap2.put("com.shazam.android", bool);
        arrayMap2.put("com.starmakerinteractive.starmaker", bool);
        arrayMap2.put("com.radio.pocketfm", bool);
        arrayMap2.put("musicplayer.playmusic.audioplayer", bool);
        arrayMap2.put("com.soundcloud.android", bool);
        arrayMap2.put("com.apple.android.music", bool);
        arrayMap2.put("com.sirius", bool);
        arrayMap2.put("com.dywx.larkplayer", bool);
        arrayMap2.put("deezer.android.app", bool);
        arrayMap2.put("com.bbc.sounds", bool);
    }

    public static boolean a(MediaMetadata mediaMetadata) {
        if (mediaMetadata == null) {
            return true;
        }
        return TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.TITLE")) && TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.ARTIST")) && TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.ALBUM"));
    }

    public static boolean b(String str) {
        return str != null && TextUtils.equals("jp.naver.line.android", str);
    }

    public static boolean c(String str) {
        return str != null && a.containsKey(str);
    }

    public static boolean d(String str) {
        return str != null && b.containsKey(str);
    }
}
