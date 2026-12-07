package com.oplus.aiunit.vision;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

@RequiresApi(api = 21)
/* loaded from: classes9.dex */
public class pha implements fvp {
    public final Context a;
    public final o07 b;
    public final SchedulerConfig c;

    public pha(Context context, o07 o07Var, SchedulerConfig schedulerConfig) {
        this.a = context;
        this.b = o07Var;
        this.c = schedulerConfig;
    }

    @Override // com.oplus.aiunit.vision.fvp
    public void a(eun eunVar, int i) {
        b(eunVar, i, false);
    }

    @Override // com.oplus.aiunit.vision.fvp
    public void b(eun eunVar, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int iC = c(eunVar);
        if (!z && d(jobScheduler, iC, i)) {
            x2b.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", eunVar);
            return;
        }
        long jO = this.b.O(eunVar);
        JobInfo.Builder builderC = this.c.c(new JobInfo.Builder(iC, componentName), eunVar.d(), jO, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", eunVar.b());
        persistableBundle.putInt("priority", xxe.a(eunVar.d()));
        if (eunVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(eunVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        x2b.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", eunVar, Integer.valueOf(iC), Long.valueOf(this.c.g(eunVar.d(), jO, i)), Long.valueOf(jO), Integer.valueOf(i));
        jobScheduler.schedule(builderC.build());
    }

    @VisibleForTesting
    public int c(eun eunVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(eunVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(xxe.a(eunVar.d())).array());
        if (eunVar.c() != null) {
            adler32.update(eunVar.c());
        }
        return (int) adler32.getValue();
    }

    public final boolean d(JobScheduler jobScheduler, int i, int i2) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i3 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
