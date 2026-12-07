package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class cuq {
    public static final djr<Long> A;
    public static final djr<Boolean> A0;
    public static final djr<Long> B;
    public static final djr<Boolean> B0;
    public static final djr<Long> C;
    public static final djr<Boolean> C0;
    public static final djr<Integer> D;
    public static final djr<Boolean> D0;
    public static final djr<Long> E;
    public static final djr<Boolean> E0;
    public static final djr<Integer> F;
    public static final djr<Boolean> F0;
    public static final djr<Integer> G;
    public static final djr<Boolean> G0;
    public static final djr<Integer> H;
    public static final djr<Boolean> H0;
    public static final djr<Integer> I;
    public static final djr<Boolean> I0;
    public static final djr<Integer> J;
    public static final djr<Boolean> J0;
    public static final djr<Long> K;
    public static final djr<Boolean> K0;
    public static final djr<Boolean> L;
    public static final djr<Boolean> L0;
    public static final djr<String> M;
    public static final djr<Boolean> M0;
    public static final djr<Long> N;
    public static final djr<Boolean> N0;
    public static final djr<Integer> O;
    public static final djr<Boolean> O0;
    public static final djr<Double> P;
    public static final djr<Boolean> P0;
    public static final djr<Integer> Q;
    public static final djr<Boolean> Q0;
    public static final djr<Integer> R;
    public static final djr<Boolean> R0;
    public static final djr<Integer> S;
    public static final djr<Boolean> S0;
    public static final djr<Integer> T;
    public static djr<Boolean> T0;
    public static final djr<Long> U;
    public static final djr<Boolean> U0;
    public static final djr<Long> V;
    public static final djr<Boolean> V0;
    public static final djr<Integer> W;
    public static final djr<Boolean> W0;
    public static final djr<Integer> X;
    public static final djr<Boolean> X0;
    public static final djr<String> Y;
    public static final djr<Boolean> Y0;
    public static final djr<String> Z;
    public static final djr<Boolean> Z0;
    public static final List<djr<?>> a = Collections.synchronizedList(new ArrayList());
    public static final djr<String> a0;
    public static final djr<Boolean> a1;
    public static final djr<Long> b;
    public static final djr<Long> b0;
    public static final djr<Boolean> b1;
    public static final djr<Long> c;
    public static final djr<String> c0;
    public static final djr<Boolean> c1;
    public static final djr<Long> d;
    public static final djr<String> d0;
    public static final djr<Boolean> d1;
    public static final djr<Long> e;
    public static final djr<String> e0;
    public static final djr<Boolean> e1;
    public static final djr<String> f;
    public static final djr<String> f0;
    public static final djr<Boolean> f1;
    public static final djr<String> g;
    public static final djr<Boolean> g0;
    public static final djr<Integer> h;
    public static final djr<Boolean> h0;
    public static final djr<Integer> i;
    public static final djr<Boolean> i0;
    public static final djr<Integer> j;
    public static final djr<Boolean> j0;
    public static final djr<Integer> k;
    public static final djr<Boolean> k0;
    public static final djr<Integer> l;
    public static final djr<Boolean> l0;
    public static final djr<Integer> m;
    public static final djr<Boolean> m0;
    public static final djr<Integer> n;
    public static final djr<Boolean> n0;
    public static final djr<Integer> o;
    public static final djr<Boolean> o0;
    public static final djr<Integer> p;
    public static final djr<Boolean> p0;
    public static final djr<Integer> q;
    public static final djr<Integer> q0;
    public static final djr<String> r;

    /* renamed from: r0, reason: collision with root package name */
    public static final djr<Boolean> f124r0;
    public static final djr<Long> s;
    public static final djr<Boolean> s0;
    public static final djr<Long> t;
    public static final djr<Boolean> t0;
    public static final djr<Long> u;
    public static final djr<Boolean> u0;
    public static final djr<Long> v;
    public static final djr<Boolean> v0;
    public static final djr<Long> w;
    public static final djr<Boolean> w0;
    public static final djr<Long> x;
    public static final djr<String> x0;
    public static final djr<Long> y;
    public static final djr<Boolean> y0;
    public static final djr<Long> z;
    public static final djr<Boolean> z0;

    static {
        Collections.synchronizedSet(new HashSet());
        b = a("measurement.ad_id_cache_time", 10000L, 10000L, new uir() { // from class: com.oplus.aiunit.vision.nuq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.a());
            }
        });
        c = a("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, 3600000L, new uir() { // from class: com.oplus.aiunit.vision.ixq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.z());
            }
        });
        d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new uir() { // from class: com.oplus.aiunit.vision.i1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.O());
            }
        });
        e = a("measurement.config.cache_time", 86400000L, 3600000L, new uir() { // from class: com.oplus.aiunit.vision.q3r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.B());
            }
        });
        f = a("measurement.config.url_scheme", "https", "https", new uir() { // from class: com.oplus.aiunit.vision.v6r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.p();
            }
        });
        g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new uir() { // from class: com.oplus.aiunit.vision.s8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.o();
            }
        });
        h = a("measurement.upload.max_bundles", 100, 100, new uir() { // from class: com.oplus.aiunit.vision.mbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.c());
            }
        });
        i = a("measurement.upload.max_batch_size", 65536, 65536, new uir() { // from class: com.oplus.aiunit.vision.aer
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.k());
            }
        });
        j = a("measurement.upload.max_bundle_size", 65536, 65536, new uir() { // from class: com.oplus.aiunit.vision.phr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.b());
            }
        });
        k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new uir() { // from class: com.oplus.aiunit.vision.zvq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.f());
            }
        });
        l = a("measurement.upload.max_events_per_day", 100000, 100000, new uir() { // from class: com.oplus.aiunit.vision.rdr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.g());
            }
        });
        m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new uir() { // from class: com.oplus.aiunit.vision.rfr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.e());
            }
        });
        n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new uir() { // from class: com.oplus.aiunit.vision.huq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.h());
            }
        });
        o = a("measurement.upload.max_conversions_per_day", 10000, 10000, new uir() { // from class: com.oplus.aiunit.vision.vvq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.d());
            }
        });
        p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new uir() { // from class: com.oplus.aiunit.vision.kwq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.j());
            }
        });
        q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new uir() { // from class: com.oplus.aiunit.vision.fwq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.H());
            }
        });
        r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new uir() { // from class: com.oplus.aiunit.vision.swq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.x();
            }
        });
        s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new uir() { // from class: com.oplus.aiunit.vision.nwq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.V());
            }
        });
        t = a("measurement.upload.window_interval", 3600000L, 3600000L, new uir() { // from class: com.oplus.aiunit.vision.axq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.n());
            }
        });
        u = a("measurement.upload.interval", 3600000L, 3600000L, new uir() { // from class: com.oplus.aiunit.vision.wwq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.X());
            }
        });
        v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new uir() { // from class: com.oplus.aiunit.vision.exq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.P());
            }
        });
        w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new uir() { // from class: com.oplus.aiunit.vision.fzq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.C());
            }
        });
        x = a("measurement.upload.minimum_delay", 500L, 500L, new uir() { // from class: com.oplus.aiunit.vision.wzq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.N());
            }
        });
        y = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new uir() { // from class: com.oplus.aiunit.vision.qzq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.M());
            }
        });
        z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new uir() { // from class: com.oplus.aiunit.vision.f0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.S());
            }
        });
        A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new uir() { // from class: com.oplus.aiunit.vision.a0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.Q());
            }
        });
        B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new uir() { // from class: com.oplus.aiunit.vision.o0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.W());
            }
        });
        C = a("measurement.upload.retry_time", 1800000L, 1800000L, new uir() { // from class: com.oplus.aiunit.vision.j0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.m());
            }
        });
        D = a("measurement.upload.retry_count", 6, 6, new uir() { // from class: com.oplus.aiunit.vision.z0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.l());
            }
        });
        E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new uir() { // from class: com.oplus.aiunit.vision.t0r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.i());
            }
        });
        F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new uir() { // from class: com.oplus.aiunit.vision.q1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.E());
            }
        });
        G = a("measurement.audience.filter_result_max_count", 200, 200, new uir() { // from class: com.oplus.aiunit.vision.m1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.J());
            }
        });
        H = a("measurement.upload.max_public_user_properties", 25, 25, null);
        I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
        J = a("measurement.upload.max_public_event_params", 25, 25, null);
        K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new uir() { // from class: com.oplus.aiunit.vision.z1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.R());
            }
        });
        Boolean bool = Boolean.FALSE;
        L = a("measurement.test.boolean_flag", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.t1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(pqs.e());
            }
        });
        M = a("measurement.test.string_flag", "---", "---", new uir() { // from class: com.oplus.aiunit.vision.i2r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return pqs.d();
            }
        });
        N = a("measurement.test.long_flag", -1L, -1L, new uir() { // from class: com.oplus.aiunit.vision.d2r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(pqs.c());
            }
        });
        O = a("measurement.test.int_flag", -2, -2, new uir() { // from class: com.oplus.aiunit.vision.w2r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) pqs.b());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        P = a("measurement.test.double_flag", dValueOf, dValueOf, new uir() { // from class: com.oplus.aiunit.vision.n2r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Double.valueOf(pqs.a());
            }
        });
        Q = a("measurement.experiment.max_ids", 50, 50, new uir() { // from class: com.oplus.aiunit.vision.m3r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.I());
            }
        });
        R = a("measurement.upload.max_item_scoped_custom_parameters", 27, 27, new uir() { // from class: com.oplus.aiunit.vision.j3r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.K());
            }
        });
        S = a("measurement.upload.max_event_parameter_value_length", 100, 100, new uir() { // from class: com.oplus.aiunit.vision.f4r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.G());
            }
        });
        T = a("measurement.max_bundles_per_iteration", 100, 100, new uir() { // from class: com.oplus.aiunit.vision.a4r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.A());
            }
        });
        U = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new uir() { // from class: com.oplus.aiunit.vision.q5r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.T());
            }
        });
        Long lValueOf = Long.valueOf(GlobalBean.ACCOUNT_INTERVAL_TIME);
        V = a("measurement.redaction.app_instance_id.ttl", lValueOf, lValueOf, new uir() { // from class: com.oplus.aiunit.vision.m5r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.U());
            }
        });
        W = a("measurement.rb.attribution.client.min_ad_services_version", 7, 7, new uir() { // from class: com.oplus.aiunit.vision.z5r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.L());
            }
        });
        X = a("measurement.dma_consent.max_daily_dcu_realtime_events", 1, 1, new uir() { // from class: com.oplus.aiunit.vision.w5r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) kls.F());
            }
        });
        Y = a("measurement.rb.attribution.uri_scheme", "https", "https", new uir() { // from class: com.oplus.aiunit.vision.g6r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.w();
            }
        });
        Z = a("measurement.rb.attribution.uri_authority", "google-analytics.com", "google-analytics.com", new uir() { // from class: com.oplus.aiunit.vision.d6r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.t();
            }
        });
        a0 = a("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", "privacy-sandbox/register-app-conversion", new uir() { // from class: com.oplus.aiunit.vision.q6r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.u();
            }
        });
        b0 = a("measurement.session.engagement_interval", 3600000L, 3600000L, new uir() { // from class: com.oplus.aiunit.vision.a7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Long.valueOf(kls.D());
            }
        });
        c0 = a("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid,com.zeptolab.cats.google,in.crossy.daily_crossword", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid,com.zeptolab.cats.google,in.crossy.daily_crossword", new uir() { // from class: com.oplus.aiunit.vision.h7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.r();
            }
        });
        d0 = a("measurement.rb.attribution.user_properties", "_npa,npa", "_npa,npa", new uir() { // from class: com.oplus.aiunit.vision.e7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.y();
            }
        });
        e0 = a("measurement.rb.attribution.event_params", "value|currency", "value|currency", new uir() { // from class: com.oplus.aiunit.vision.p7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.q();
            }
        });
        f0 = a("measurement.rb.attribution.query_parameters_to_remove", "", "", new uir() { // from class: com.oplus.aiunit.vision.l7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.v();
            }
        });
        Boolean bool2 = Boolean.TRUE;
        g0 = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.x7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(qrs.a());
            }
        });
        h0 = a("measurement.quality.checksum", bool, bool, null);
        i0 = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.u7r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(yns.c());
            }
        });
        j0 = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.g8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(yns.b());
            }
        });
        k0 = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.b8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(yns.d());
            }
        });
        l0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.k8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(nqs.b());
            }
        });
        m0 = a("measurement.sdk.collection.deep_link_gclid.client.dev", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.x8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(nqs.a());
            }
        });
        n0 = a("measurement.sdk.collection.market_referrer_gclid.service", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.i9r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(nqs.c());
            }
        });
        o0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.e9r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ats.b());
            }
        });
        p0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.p9r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(cts.a());
            }
        });
        q0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new uir() { // from class: com.oplus.aiunit.vision.k9r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Integer.valueOf((int) bms.a());
            }
        });
        f124r0 = a("measurement.service.store_null_safelist", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.yar
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(mns.b());
            }
        });
        s0 = a("measurement.service.store_safelist", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.var
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(mns.c());
            }
        });
        t0 = a("measurement.collection.enable_session_stitching_token.first_open_fix", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.cbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(css.b());
            }
        });
        u0 = a("measurement.session_stitching_token_enabled", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.jbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(css.c());
            }
        });
        v0 = a("measurement.sgtm.service", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.fbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(oss.c());
            }
        });
        w0 = a("measurement.sgtm.preview_mode_enabled", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.obr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(oss.b());
            }
        });
        x0 = a("measurement.sgtm.app_allowlist", "de.zalando.mobile.internal,de.zalando.mobile.internal.debug,de.zalando.lounge.dev,grit.storytel.app,com.rbc.mobile.android,com.rbc.mobile.android,com.dylvian.mango.activities,com.home24.android,com.home24.android.staging,se.lf.mobile.android,se.lf.mobile.android.beta,se.lf.mobile.android.rc,se.lf.mobile.android.test,se.lf.mobile.android.test.debug,com.boots.flagship.android,com.boots.flagshiproi.android,de.zalando.mobile,com.trivago,com.getyourguide.android,es.mobail.meliarewards,se.nansen.coop.debug,se.nansen.coop,se.coop.coop.qa", "de.zalando.mobile.internal,de.zalando.mobile.internal.debug,de.zalando.lounge.dev,grit.storytel.app,com.rbc.mobile.android,com.rbc.mobile.android,com.dylvian.mango.activities,com.home24.android,com.home24.android.staging,se.lf.mobile.android,se.lf.mobile.android.beta,se.lf.mobile.android.rc,se.lf.mobile.android.test,se.lf.mobile.android.test.debug,com.boots.flagship.android,com.boots.flagshiproi.android,de.zalando.mobile,com.trivago,com.getyourguide.android,es.mobail.meliarewards,se.nansen.coop.debug,se.nansen.coop,se.coop.coop.qa", new uir() { // from class: com.oplus.aiunit.vision.zbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return kls.s();
            }
        });
        y0 = a("measurement.gmscore_feature_tracking", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.wbr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(rps.b());
            }
        });
        z0 = a("measurement.fix_health_monitor_stack_trace", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.jcr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(fps.b());
            }
        });
        A0 = a("measurement.item_scoped_custom_parameters.client", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.ecr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(dqs.b());
            }
        });
        B0 = a("measurement.item_scoped_custom_parameters.service", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.vcr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(dqs.c());
            }
        });
        C0 = a("measurement.rb.attribution.service", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.mcr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.e());
            }
        });
        D0 = a("measurement.rb.attribution.client2", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.ndr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.b());
            }
        });
        E0 = a("measurement.rb.attribution.uuid_generation", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.xdr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.g());
            }
        });
        F0 = a("measurement.rb.attribution.enable_trigger_redaction", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.vdr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.f());
            }
        });
        a("measurement.rb.attribution.followup1.service", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.eer
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.c());
            }
        });
        G0 = a("measurement.rb.attribution.registration_regardless_consent", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.ker
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.d());
            }
        });
        H0 = a("measurement.rb.attribution.improved_retry", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.her
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(srs.h());
            }
        });
        I0 = a("measurement.client.sessions.enable_fix_background_engagement", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.ver
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ess.a());
            }
        });
        J0 = a("measurement.client.sessions.enable_pause_engagement_in_background", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.rer
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ess.b());
            }
        });
        K0 = a("measurement.dma_consent.service_dcu_event2", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.wfr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(jns.c());
            }
        });
        L0 = a("measurement.dma_consent.services_database_update_fix", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.ehr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(jns.b());
            }
        });
        M0 = a("measurement.dma_consent.separate_service_calls_fix", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.zgr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(jns.a());
            }
        });
        N0 = a("measurement.dma_consent.set_consent_inline_on_worker", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.lhr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(jns.d());
            }
        });
        O0 = a("measurement.service.deferred_first_open", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.ihr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(tms.b());
            }
        });
        P0 = a("measurement.gbraid_campaign.gbraid.client.dev", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.uhr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(pps.c());
            }
        });
        Q0 = a("measurement.gbraid_campaign.gbraid.service", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.cir
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(pps.d());
            }
        });
        R0 = a("measurement.gbraid_campaign.deep_link_gbraid.client.dev", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.yhr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(pps.b());
            }
        });
        S0 = a("measurement.gbraid_campaign.market_referrer_gbraid.service", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.lir
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(pps.e());
            }
        });
        T0 = a("measurement.increase_param_lengths", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.gir
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(bqs.b());
            }
        });
        U0 = a("measurement.disable_npa_for_dasher_and_unicorn", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.yuq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(wms.b());
            }
        });
        V0 = a("measurement.tcf.client", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.suq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(qss.b());
            }
        });
        W0 = a("measurement.tcf.service", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.ivq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(qss.c());
            }
        });
        X0 = a("measurement.consent_regional_defaults.service", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.cvq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(nls.c());
            }
        });
        Y0 = a("measurement.consent_regional_defaults.client", bool, bool, new uir() { // from class: com.oplus.aiunit.vision.svq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(nls.b());
            }
        });
        Z0 = a("measurement.service.consent.pfo_on_fx", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.nvq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(wns.c());
            }
        });
        a1 = a("measurement.service.consent.params_on_fx", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.lzq
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(wns.b());
            }
        });
        b1 = a("measurement.service.consent.app_start_fix", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.d1r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(wns.a());
            }
        });
        c1 = a("measurement.consent.stop_reset_on_storage_denied.client", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.v3r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ems.b());
            }
        });
        d1 = a("measurement.consent.stop_reset_on_storage_denied.service", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.l6r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ems.c());
            }
        });
        e1 = a("measurement.consent.scrub_audience_data_analytics_consent", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.o8r
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(ems.d());
            }
        });
        f1 = a("measurement.fix_engagement_on_reset_analytics_data", bool2, bool2, new uir() { // from class: com.oplus.aiunit.vision.abr
            @Override // com.oplus.aiunit.vision.uir
            public final Object zza() {
                return Boolean.valueOf(dps.a());
            }
        });
    }

    public static <V> djr<V> a(String str, V v2, V v3, uir<V> uirVar) {
        djr<V> djrVar = new djr<>(str, v2, v3, uirVar);
        a.add(djrVar);
        return djrVar;
    }

    public static Map<String, String> c(Context context) {
        vnr vnrVarA = vnr.a(context.getContentResolver(), yqr.a("com.google.android.gms.measurement"), new Runnable() { // from class: com.oplus.aiunit.vision.vtq
            @Override // java.lang.Runnable
            public final void run() {
                tqr.m();
            }
        });
        return vnrVarA == null ? Collections.EMPTY_MAP : vnrVarA.b();
    }
}
