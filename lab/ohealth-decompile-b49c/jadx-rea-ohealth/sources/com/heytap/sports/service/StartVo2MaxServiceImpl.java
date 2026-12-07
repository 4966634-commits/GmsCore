package com.heytap.sports.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.StartVo2MaxService;
import com.heytap.sports.record.vo2max.Vo2MaxService;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sports/vo2Max")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/service/StartVo2MaxServiceImpl;", "Lcom/heytap/health/sport/services/StartVo2MaxService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "s1", "(Landroid/content/Context;)V", "init", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class StartVo2MaxServiceImpl implements StartVo2MaxService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.sport.services.StartVo2MaxService
    @SuppressLint({"HealthLint_AndroidServiceDetector"})
    public void s1(@Nullable Context context) {
        try {
            if (context == null) {
                f2b.o("StartVo2MaxServiceImpl", "startVo2MaxService context is null");
                return;
            }
            Intent intent = new Intent(context, (Class<?>) Vo2MaxService.class);
            intent.setPackage(context.getPackageName());
            intent.putExtra("VO2MAX_SERVICE_COMMAND", "command_record_sync");
            context.startService(intent);
            f2b.o("StartVo2MaxServiceImpl", "startVo2MaxService");
        } catch (Exception e) {
            f2b.c("StartVo2MaxServiceImpl", "startVo2MaxService exception:" + e.getMessage());
        }
    }
}
