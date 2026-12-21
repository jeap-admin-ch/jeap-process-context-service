package ch.admin.bit.jeap.processcontext.domain.processtemplate;

import lombok.Builder;
import lombok.NonNull;
import lombok.Singular;
import lombok.Value;

import java.util.List;

@Value
public class ProcessRelationPattern {
    String name;
    ProcessRelationRoleType roleType;
    String originRole;
    String targetRole;
    ProcessRelationRoleVisibility visibility;
    /**
     * The messages this relation is derived from. All sources create the same relation, so a relation to the same
     * related process is created only once, no matter how many of the source messages are received.
     */
    List<ProcessRelationSource> sources;

    @Builder
    public ProcessRelationPattern(@NonNull String name,
                                  @NonNull ProcessRelationRoleType roleType,
                                  @NonNull String originRole,
                                  @NonNull String targetRole,
                                  @NonNull ProcessRelationRoleVisibility visibility,
                                  @NonNull @Singular List<ProcessRelationSource> sources) {
        if (sources.isEmpty()) {
            throw new IllegalArgumentException("Process relation pattern '" + name + "' requires at least one source");
        }
        this.name = name;
        this.roleType = roleType;
        this.originRole = originRole;
        this.targetRole = targetRole;
        this.visibility = visibility;
        this.sources = List.copyOf(sources);
    }

    /**
     * @return the sources of this pattern for the given message name
     */
    public List<ProcessRelationSource> getSourcesByMessageName(String messageName) {
        return sources.stream()
                .filter(source -> source.getMessageName().equals(messageName))
                .toList();
    }
}
