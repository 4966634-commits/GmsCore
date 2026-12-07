package com.heytap.sports.cast.watch.reverse;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.reverse.a;
import com.oplus.aiunit.vision.tok;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/b;", "", "Lcom/heytap/sports/cast/watch/reverse/a;", NotificationCompat.CATEGORY_EVENT, "", "b", "(Lcom/heytap/sports/cast/watch/reverse/a;)V", "Lkotlin/Function0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "openRealtimePage", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "onEvent", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> openRealtimePage;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<a, Unit> onEvent;

    public final void b(a event) {
        if (event instanceof a.Started) {
            tok.a.a(((a.Started) event).getSnapshot());
            this.openRealtimePage.invoke();
        }
        this.onEvent.invoke(event);
    }
}
