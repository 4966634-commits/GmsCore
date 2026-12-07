package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.health.watch.music.api.IMusicControlAidl;
import com.heytap.health.watch.music.control.MusicControlApiImpl;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public class gmc implements vo9<IMusicControlAidl> {
    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NonNull Context context) {
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NonNull Context context) {
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IMusicControlAidl c() {
        return MusicControlApiImpl.c().b();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void dump(@NonNull PrintWriter printWriter, String[] strArr) {
        MusicControlApiImpl.c().a(printWriter, strArr);
    }
}
