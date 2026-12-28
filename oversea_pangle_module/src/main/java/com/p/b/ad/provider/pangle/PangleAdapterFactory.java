package com.p.b.ad.provider.pangle;

import com.p.b.ad.core.AdFormat;
import com.p.b.ad.core.AdSlot;
import com.p.b.ad.provider.AdAdapterFactory;
import com.p.b.pl223.hhoosstt.GAdBase;

/** Pangle 四格式 Adapter 工厂。 */
final class PangleAdapterFactory implements AdAdapterFactory {
    private final PangleProvider provider;

    PangleAdapterFactory(PangleProvider provider) {
        this.provider = provider;
    }

    @Override
    public GAdBase create(AdSlot slot) {
        if (slot == null || slot.getPlacementId().isEmpty()) return null;
        if (slot.getFormat() == AdFormat.APP_OPEN) {
            return new PangleAppOpenAdapter(slot, provider.getCapabilities(slot.getFormat()));
        }
        if (slot.getFormat() == AdFormat.INTERSTITIAL) {
            return new PangleInterstitialAdapter(slot, provider.getCapabilities(slot.getFormat()));
        }
        if (slot.getFormat() == AdFormat.REWARDED) {
            return new PangleRewardAdapter(slot, provider.getCapabilities(slot.getFormat()));
        }
        if (slot.getFormat() == AdFormat.NATIVE) {
            return new PangleNativeAdapter(slot, provider.getCapabilities(slot.getFormat()));
        }
        return null;
    }
}
