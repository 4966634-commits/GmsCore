package com.heytap.sports.cast.course;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
final /* synthetic */ class SportCastCourseProjectionServiceImpl$isCourseProjectionSupported$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public SportCastCourseProjectionServiceImpl$isCourseProjectionSupported$2(Object obj) {
        super(0, obj, SportCastCourseProjectionServiceImpl.class, "isScreenCastSwitchEnabled", "isScreenCastSwitchEnabled()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((SportCastCourseProjectionServiceImpl) this.receiver).l4());
    }
}
