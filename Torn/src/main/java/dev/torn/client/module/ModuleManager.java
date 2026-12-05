package dev.torn.client.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class ModuleManager {
    private final List<ClientModule> modules = new ArrayList<>();

    public void register(ClientModule module) {
        java.util.Objects.requireNonNull(module, "module");
        if (find(module.name()).isPresent()) throw new IllegalArgumentException("Duplicate module: " + module.name());
        modules.add(module);
    }
    public List<ClientModule> all() { return Collections.unmodifiableList(modules); }
    public List<ClientModule> inCategory(ModuleCategory category) {
        return modules.stream().filter(m -> m.category() == category).toList();
    }
    public Optional<ClientModule> find(String name) {
        return modules.stream().filter(m -> m.name().equalsIgnoreCase(name)).findFirst();
    }
    public void tick() {
        for (ClientModule module : List.copyOf(modules)) {
            if (!module.enabled()) continue;
            try {
                module.onClientTick();
            } catch (RuntimeException failure) {
                try { module.setEnabled(false); } catch (RuntimeException cleanupFailure) {
                    failure.addSuppressed(cleanupFailure);
                }
                java.util.logging.Logger.getLogger("Torn").log(java.util.logging.Level.SEVERE,
                        "Disabled module '" + module.name() + "' after a tick failure", failure);
            }
        }
    }
}
