package com.oplus.aiunit.vision;

import com.coloros.platformalarmclock.PlatformClockInfo;

/* loaded from: classes9.dex */
public interface voe {
    void a(boolean z);

    void alarmClockRing(PlatformClockInfo platformClockInfo);

    void dismissClock(long j);

    void onDataChanged(int i, int i2, long j);

    void snoozeClock(long j);
}
