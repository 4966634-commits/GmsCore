package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.eun;
import com.oplus.aiunit.vision.run;
import com.oplus.aiunit.vision.xxe;

@RequiresApi(api = 21)
/* loaded from: classes9.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        run.f(getApplicationContext());
        eun.a aVarD = eun.a().b(string).d(xxe.b(i));
        if (string2 != null) {
            aVarD.c(Base64.decode(string2, 0));
        }
        run.c().e().m(aVarD.a(), i2, new Runnable() { // from class: com.oplus.aiunit.vision.qha
            @Override // java.lang.Runnable
            public final void run() {
                this.i.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
