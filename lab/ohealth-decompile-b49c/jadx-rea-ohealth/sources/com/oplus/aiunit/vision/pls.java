package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;

/* loaded from: classes3.dex */
public final class pls implements pks {
    public static final tqr<String> A;
    public static final tqr<String> B;
    public static final tqr<String> C;
    public static final tqr<String> D;
    public static final tqr<Long> E;
    public static final tqr<Long> F;
    public static final tqr<Long> G;
    public static final tqr<Long> H;
    public static final tqr<Long> I;
    public static final tqr<Long> J;
    public static final tqr<Long> K;
    public static final tqr<Long> L;
    public static final tqr<Long> M;
    public static final tqr<Long> N;
    public static final tqr<Long> O;
    public static final tqr<Long> P;
    public static final tqr<Long> Q;
    public static final tqr<Long> R;
    public static final tqr<Long> S;
    public static final tqr<Long> T;
    public static final tqr<Long> U;
    public static final tqr<String> V;
    public static final tqr<Long> W;
    public static final tqr<String> X;
    public static final tqr<Long> a;
    public static final tqr<Long> b;
    public static final tqr<Long> c;
    public static final tqr<Long> d;
    public static final tqr<String> e;
    public static final tqr<String> f;
    public static final tqr<Long> g;
    public static final tqr<Long> h;
    public static final tqr<String> i;
    public static final tqr<Long> j;
    public static final tqr<Long> k;
    public static final tqr<Long> l;
    public static final tqr<Long> m;
    public static final tqr<Long> n;
    public static final tqr<Long> o;
    public static final tqr<Long> p;
    public static final tqr<Long> q;
    public static final tqr<Long> r;
    public static final tqr<Long> s;
    public static final tqr<Long> t;
    public static final tqr<String> u;
    public static final tqr<Long> v;
    public static final tqr<Long> w;
    public static final tqr<Long> x;
    public static final tqr<String> y;
    public static final tqr<Long> z;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.b("measurement.ad_id_cache_time", 10000L);
        b = dtrVarE.b("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L);
        c = dtrVarE.b("measurement.max_bundles_per_iteration", 100L);
        d = dtrVarE.b("measurement.config.cache_time", 86400000L);
        dtrVarE.c("measurement.log_tag", "FA");
        e = dtrVarE.c("measurement.config.url_authority", "app-measurement.com");
        f = dtrVarE.c("measurement.config.url_scheme", "https");
        g = dtrVarE.b("measurement.upload.debug_upload_interval", 1000L);
        h = dtrVarE.b("measurement.session.engagement_interval", 3600000L);
        i = dtrVarE.c("measurement.rb.attribution.event_params", "value|currency");
        dtrVarE.b("measurement.id.rb.attribution.app_allowlist", 0L);
        j = dtrVarE.b("measurement.lifetimevalue.max_currency_tracked", 4L);
        k = dtrVarE.b("measurement.dma_consent.max_daily_dcu_realtime_events", 1L);
        l = dtrVarE.b("measurement.upload.max_event_parameter_value_length", 100L);
        m = dtrVarE.b("measurement.store.max_stored_events_per_app", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
        n = dtrVarE.b("measurement.experiment.max_ids", 50L);
        o = dtrVarE.b("measurement.audience.filter_result_max_count", 200L);
        p = dtrVarE.b("measurement.upload.max_item_scoped_custom_parameters", 27L);
        q = dtrVarE.b("measurement.rb.attribution.client.min_ad_services_version", 7L);
        r = dtrVarE.b("measurement.alarm_manager.minimum_interval", 60000L);
        s = dtrVarE.b("measurement.upload.minimum_delay", 500L);
        t = dtrVarE.b("measurement.monitoring.sample_period_millis", 86400000L);
        u = dtrVarE.c("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid,com.zeptolab.cats.google,in.crossy.daily_crossword");
        v = dtrVarE.b("measurement.upload.realtime_upload_interval", 10000L);
        w = dtrVarE.b("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        dtrVarE.b("measurement.config.cache_time.service", 3600000L);
        x = dtrVarE.b("measurement.service_client.idle_disconnect_millis", 5000L);
        dtrVarE.c("measurement.log_tag.service", "FA-SVC");
        y = dtrVarE.c("measurement.sgtm.app_allowlist", "de.zalando.mobile.internal,de.zalando.mobile.internal.debug,de.zalando.lounge.dev,grit.storytel.app,com.rbc.mobile.android,com.rbc.mobile.android,com.dylvian.mango.activities,com.home24.android,com.home24.android.staging,se.lf.mobile.android,se.lf.mobile.android.beta,se.lf.mobile.android.rc,se.lf.mobile.android.test,se.lf.mobile.android.test.debug,com.boots.flagship.android,com.boots.flagshiproi.android,de.zalando.mobile,com.trivago,com.getyourguide.android,es.mobail.meliarewards,se.nansen.coop.debug,se.nansen.coop,se.coop.coop.qa");
        z = dtrVarE.b("measurement.upload.stale_data_deletion_interval", 86400000L);
        A = dtrVarE.c("measurement.rb.attribution.uri_authority", "google-analytics.com");
        B = dtrVarE.c("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion");
        C = dtrVarE.c("measurement.rb.attribution.query_parameters_to_remove", "");
        D = dtrVarE.c("measurement.rb.attribution.uri_scheme", "https");
        E = dtrVarE.b("measurement.sdk.attribution.cache.ttl", 604800000L);
        F = dtrVarE.b("measurement.redaction.app_instance_id.ttl", SDKConfig.ACCOUNT_INTERVAL_TIME);
        G = dtrVarE.b("measurement.upload.backoff_period", 43200000L);
        H = dtrVarE.b("measurement.upload.initial_upload_delay_time", 15000L);
        I = dtrVarE.b("measurement.upload.interval", 3600000L);
        J = dtrVarE.b("measurement.upload.max_bundle_size", 65536L);
        K = dtrVarE.b("measurement.upload.max_bundles", 100L);
        L = dtrVarE.b("measurement.upload.max_conversions_per_day", 500L);
        M = dtrVarE.b("measurement.upload.max_error_events_per_day", 1000L);
        N = dtrVarE.b("measurement.upload.max_events_per_bundle", 1000L);
        O = dtrVarE.b("measurement.upload.max_events_per_day", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
        P = dtrVarE.b("measurement.upload.max_public_events_per_day", 50000L);
        Q = dtrVarE.b("measurement.upload.max_queue_time", 2419200000L);
        R = dtrVarE.b("measurement.upload.max_realtime_events_per_day", 10L);
        S = dtrVarE.b("measurement.upload.max_batch_size", 65536L);
        T = dtrVarE.b("measurement.upload.retry_count", 6L);
        U = dtrVarE.b("measurement.upload.retry_time", 1800000L);
        V = dtrVarE.c("measurement.upload.url", "https://app-measurement.com/a");
        W = dtrVarE.b("measurement.upload.window_interval", 3600000L);
        X = dtrVarE.c("measurement.rb.attribution.user_properties", "_npa,npa");
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long a() {
        return L.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long b() {
        return J.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String c() {
        return X.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String d() {
        return D.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String e() {
        return V.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long f() {
        return O.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long g() {
        return U.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long h() {
        return W.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long i() {
        return S.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long j() {
        return T.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String k() {
        return i.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String l() {
        return B.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String m() {
        return y.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String n() {
        return A.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zza() {
        return a.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzab() {
        return K.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzad() {
        return M.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzae() {
        return N.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzag() {
        return P.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzah() {
        return Q.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzai() {
        return R.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String zzan() {
        return e.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String zzao() {
        return f.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String zzaq() {
        return u.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final String zzau() {
        return C.f();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzb() {
        return b.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzc() {
        return c.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzd() {
        return d.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zze() {
        return g.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzf() {
        return h.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzg() {
        return j.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzh() {
        return k.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzi() {
        return l.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzj() {
        return m.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzk() {
        return n.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzl() {
        return o.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzm() {
        return p.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzn() {
        return q.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzo() {
        return r.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzp() {
        return s.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzq() {
        return t.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzr() {
        return v.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzs() {
        return w.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzt() {
        return x.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzu() {
        return z.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzv() {
        return E.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzw() {
        return F.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzx() {
        return G.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzy() {
        return H.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.pks
    public final long zzz() {
        return I.f().longValue();
    }
}
