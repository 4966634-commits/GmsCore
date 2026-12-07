package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ptb;

/* loaded from: classes9.dex */
public class i6b extends g6b<nka, d0h<?>> implements ptb {
    public ptb.a e;

    public i6b(long j) {
        super(j);
    }

    @Override // com.oplus.aiunit.vision.ptb
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // com.oplus.aiunit.vision.ptb
    @Nullable
    public /* bridge */ /* synthetic */ d0h c(@NonNull nka nkaVar, @Nullable d0h d0hVar) {
        return (d0h) super.k(nkaVar, d0hVar);
    }

    @Override // com.oplus.aiunit.vision.ptb
    public void d(@NonNull ptb.a aVar) {
        this.e = aVar;
    }

    @Override // com.oplus.aiunit.vision.ptb
    @Nullable
    public /* bridge */ /* synthetic */ d0h e(@NonNull nka nkaVar) {
        return (d0h) super.l(nkaVar);
    }

    @Override // com.oplus.aiunit.vision.g6b
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(@Nullable d0h<?> d0hVar) {
        return d0hVar == null ? super.i(null) : d0hVar.getSize();
    }

    @Override // com.oplus.aiunit.vision.g6b
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(@NonNull nka nkaVar, @Nullable d0h<?> d0hVar) {
        ptb.a aVar = this.e;
        if (aVar == null || d0hVar == null) {
            return;
        }
        aVar.a(d0hVar);
    }
}
