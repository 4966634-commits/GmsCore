package com.oplus.aiunit.vision;

import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.text.format.DateUtils;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public final class qrb {
    public final LinkedList<a> a = new LinkedList<>();
    public int b = 0;
    public final MediaMetadata c;
    public final boolean d;

    public static final class a {
        public long a;
        public int b;

        @Nullable
        public PlaybackState c;

        @Nullable
        public MediaMetadata d;

        public static a a(MediaMetadata mediaMetadata) {
            a aVar = new a();
            aVar.a = System.currentTimeMillis();
            aVar.b = 1;
            aVar.d = mediaMetadata;
            return aVar;
        }

        public static a b(PlaybackState playbackState) {
            a aVar = new a();
            aVar.a = System.currentTimeMillis();
            aVar.b = 2;
            aVar.c = playbackState;
            return aVar;
        }

        public long c(a aVar) {
            return this.a - aVar.a;
        }

        public boolean d() {
            return this.b == 1;
        }

        public boolean e() {
            return this.b == 2;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("MediaOperation{mTimestamp=");
            sb.append(DateUtils.formatDateTime(jf8.a(), this.a, 1));
            sb.append(", mType=");
            sb.append(this.b);
            String str2 = "";
            if (this.d == null) {
                str = "";
            } else {
                str = ", title= " + this.d.getString("android.media.metadata.TITLE");
            }
            sb.append(str);
            if (this.c != null) {
                str2 = ", state= " + this.c.getState();
            }
            sb.append(str2);
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }
    }

    public qrb(String str) {
        this.d = c27.d(str);
        this.c = new MediaMetadata.Builder().putString("android.media.metadata.TITLE", ml0.d(str)).putString("android.media.metadata.ARTIST", " ").build();
    }

    public final void a(a aVar) {
        if (this.a.size() >= 12) {
            f();
        }
        this.a.addFirst(aVar);
        if (aVar.e()) {
            this.b--;
        }
        if (aVar.d()) {
            this.b++;
        }
        f2b.c("music_control", this.a.toString());
    }

    public MediaMetadata b(MediaMetadata mediaMetadata) {
        if (!this.d) {
            a aVarE = e();
            a(a.a(mediaMetadata));
            if (this.b >= 6) {
                a aVarPeekFirst = this.a.peekFirst();
                if (aVarE == null || aVarPeekFirst == null || aVarPeekFirst.c(aVarE) <= 30000) {
                    return this.c;
                }
            }
        }
        return mediaMetadata;
    }

    public PlaybackState c(PlaybackState playbackState) {
        a aVarPeekFirst;
        if (this.d || ((aVarPeekFirst = this.a.peekFirst()) != null && aVarPeekFirst.e())) {
            return playbackState;
        }
        a(a.b(playbackState));
        return playbackState;
    }

    public void d() {
        this.a.clear();
        this.b = 0;
    }

    public final a e() {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.d()) {
                return next;
            }
        }
        return null;
    }

    public final void f() {
        a aVarRemoveLast = this.a.removeLast();
        if (aVarRemoveLast.d()) {
            this.b--;
        }
        if (aVarRemoveLast.e()) {
            this.b++;
        }
    }
}
