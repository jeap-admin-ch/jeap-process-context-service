package ch.admin.bit.jeap.processcontext.repository.template.json.model;

import ch.admin.bit.jeap.processcontext.domain.processtemplate.ProcessRelationRoleType;
import ch.admin.bit.jeap.processcontext.domain.processtemplate.ProcessRelationRoleVisibility;
import lombok.Data;

import java.util.List;

@Data
public class ProcessRelationPatternDefinition {

    private String name;
    private ProcessRelationRoleType roleType;
    private String originRole;
    private String targetRole;
    private ProcessRelationRoleVisibility visibility;
    /**
     * A single source message. Mutually exclusive with {@link #sources}.
     */
    private ProcessRelationSourceDefinition source;
    /**
     * Several source messages for the same relation. Mutually exclusive with {@link #source}.
     */
    private List<ProcessRelationSourceDefinition> sources;
}
