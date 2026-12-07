package com.oplus.aiunit.vision;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.qqc;
import com.oplus.nearx.track.TrackApi;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class yon implements qqc.a {
    public static int b = 20267;
    public TrackApi a;

    public static class a implements ts9 {
        @Override // com.oplus.aiunit.vision.ts9
        public boolean a(@NonNull String str, @NonNull String str2, @Nullable Throwable th, @NonNull Object... objArr) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ts9
        public boolean b(@NonNull String str, @NonNull String str2, @Nullable Throwable th, @NonNull Object... objArr) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ts9
        public boolean c(@NonNull String str, @NonNull String str2, @Nullable Throwable th, @NonNull Object... objArr) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ts9
        public boolean d(@NonNull String str, @NonNull String str2, @Nullable Throwable th, @NonNull Object... objArr) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.ts9
        public boolean e(@NonNull String str, @NonNull String str2, @Nullable Throwable th, @NonNull Object... objArr) {
            return true;
        }

        public a() {
        }
    }

    @Override // com.oplus.aiunit.vision.qqc.a
    public void a() {
        li0.b(b);
        String strA = dxg.a();
        f2b.b("TrackApiImpl >> regionMark > " + strA);
        if (TextUtils.isEmpty(strA) || "CN".equalsIgnoreCase(strA)) {
            return;
        }
        TrackApi.b.C0598b c0598bD = new TrackApi.b.C0598b(strA).c(ml0.n()).d(true);
        if (ml0.p()) {
            c0598bD.l(new a());
        }
        TrackApi.H((Application) jf8.a(), c0598bD.a());
    }

    @Override // com.oplus.aiunit.vision.qqc.a
    public void b(String str) {
        f2b.b("TrackApiImpl >> track > " + str);
        this.a.C(str);
    }

    @Override // com.oplus.aiunit.vision.qqc.a
    public void c(String str, String str2, Map<String, Object> map) throws JSONException {
        if (this.a != null) {
            if (!dxg.d()) {
                f2b.b("TrackApiImpl >> track canceled: needUpload=false");
                return;
            }
            if (TextUtils.isEmpty(this.a.z())) {
                this.a.F(bm.a().getSsoid());
                f2b.b("TrackApiImpl >> track > " + this.a.z());
            }
            this.a.J(str, str2, map);
        }
    }

    @Override // com.oplus.aiunit.vision.qqc.a
    public void d() {
        this.a.F(bm.a().getSsoid());
    }

    @Override // com.oplus.aiunit.vision.qqc.a
    public void init() {
        a();
        TrackApi.Config configA = new TrackApi.b.a(uy6.a(jf8.a(), tg0.J), uy6.a(jf8.a(), tg0.K)).a();
        TrackApi trackApiQ = TrackApi.q(b);
        this.a = trackApiQ;
        trackApiQ.A(configA);
        d();
        f2b.b("TrackApiImpl >> init > " + this.a.z());
    }
}
