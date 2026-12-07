package com.heytap.sports.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.oplus.aiunit.vision.bdl;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes7.dex */
public class JobSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        bdl.i().g(getApplication());
        f2b.o("JobSchedulerService", "onStartJob");
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
