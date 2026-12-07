package com.heytap.sports.track;

import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.vmn;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\"\u0010\u0006\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/vmn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vmn;", "()Lcom/oplus/aiunit/vision/vmn;", "b", "(Lcom/oplus/aiunit/vision/vmn;)V", "shareTrackData", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e {

    @NotNull
    public static vmn a = new vmn(0, null, null, null, null, 0.0f, 0.0f, null, null, null, 0, null, null, null, null, null, null, null, null, 524287, null);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @NotNull
    public static final vmn a() {
        return a;
    }

    public static final void b(@NotNull vmn vmnVar) {
        Intrinsics.checkNotNullParameter(vmnVar, "<set-?>");
        a = vmnVar;
    }
}
