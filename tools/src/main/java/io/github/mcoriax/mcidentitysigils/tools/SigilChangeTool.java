package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcengine.mclibs.api.agent.AgentTool;
import io.github.mcengine.mclibs.api.agent.ToolCaller;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;

/** A sigil tool that takes arguments. */
final class SigilChangeTool implements AgentTool {

    static final String FAILED = "Error: The sigil could not be read or changed right now.";

    private final String name;
    private final String description;
    private final String schema;
    private final List<String> categories;
    private final boolean confirm;
    private final BiFunction<Map<String, Object>, ToolCaller, CompletableFuture<String>> action;

    SigilChangeTool(String name, String description, String schema, List<String> categories, boolean confirm,
                    BiFunction<Map<String, Object>, ToolCaller, CompletableFuture<String>> action) {
        this.name = name;
        this.description = description;
        this.schema = schema;
        this.categories = categories;
        this.confirm = confirm;
        this.action = action;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String getParametersJsonSchema() {
        return schema;
    }

    @Override
    public List<String> getCategories() {
        return categories;
    }

    @Override
    public String getPermission() {
        return "mcoriax.mcidentity.sigil.tool." + name;
    }

    @Override
    public boolean needsConfirmation() {
        return confirm;
    }

    @Override
    public CompletableFuture<String> execute(Map<String, Object> arguments, ToolCaller caller) {
        try {
            return action.apply(arguments, caller).exceptionally(error -> FAILED);
        } catch (RuntimeException e) {
            return CompletableFuture.completedFuture(FAILED);
        }
    }
}
