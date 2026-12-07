package com.heytap.sporthealth.blib.weiget;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/MimicTarget;", "", "", "getMimicScale", "()F", "getMimicTranslateX", "getMimicTranslateY", "Lcom/heytap/sporthealth/blib/weiget/MimicFollower;", "follower", "", "c", "(Lcom/heytap/sporthealth/blib/weiget/MimicFollower;)V", "b", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface MimicTarget {
    void b(@NotNull MimicFollower follower);

    void c(@NotNull MimicFollower follower);

    float getMimicScale();

    float getMimicTranslateX();

    float getMimicTranslateY();
}
