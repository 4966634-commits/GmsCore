package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import androidx.media3.common.MimeTypes;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class kqo {
    public a a;
    public final Context b;
    public AudioManager c;
    public final boc d;

    public static class a extends BroadcastReceiver {
        public final WeakReference<kqo> a;

        public a(kqo kqoVar) {
            this.a = new WeakReference<>(kqoVar);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kqo kqoVar;
            if (intent == null || intent.getAction() == null) {
                return;
            }
            f2b.o("music_control", "VolumeManager onReceive with action: " + intent.getAction() + ", type: " + intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1));
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (kqoVar = this.a.get()) == null || kqoVar.d == null) {
                return;
            }
            kqoVar.d.R();
        }
    }

    public kqo(Context context, boc bocVar) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = (AudioManager) applicationContext.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.d = bocVar;
        d();
    }

    public int b() {
        AudioManager audioManager = this.c;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    public int c() {
        AudioManager audioManager = this.c;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 15;
    }

    public final void d() {
        this.a = new a(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        orf.a(this.b, this.a, intentFilter, 2);
    }

    public void e() {
        a aVar = this.a;
        if (aVar != null) {
            try {
                this.b.unregisterReceiver(aVar);
            } catch (Exception unused) {
            }
        }
        this.c = null;
    }
}
