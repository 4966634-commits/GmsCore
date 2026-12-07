package com.oplus.aiunit.vision;

import com.heytap.nearx.track.TrackContext;
import com.heytap.nearx.track.event.TrackEvent;

/* loaded from: classes8.dex */
public class apn {

    public static final class a extends TrackEvent<a> {
        public a(String str, String str2) {
            super(str, str2);
        }

        public static a b(String str, String str2) {
            return new a(str, str2);
        }

        public void a() {
            commit(apn.b());
        }
    }

    public static TrackContext b() {
        return TrackContext.get(20246L);
    }
}
