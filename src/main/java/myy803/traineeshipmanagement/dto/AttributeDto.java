package myy803.traineeshipmanagement.dto;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.utils.AttributeType;

public class AttributeDto {
    private int id;
    private String name;
    private AttributeType type;

    public AttributeDto() {}

    public AttributeDto(int id, String name, AttributeType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AttributeType getType() {
        return type;
    }

    public void setType(AttributeType type) {
        this.type = type;
    }

    public Object createEntity() {
        Object obj = null;
        switch (this.type) {
            case SKILL -> {
                Skill skill = new Skill();
                skill.setSkillId(this.id);
                skill.setName(this.name);
                obj = skill;
            }
            case INTEREST -> {
                Interest interest = new Interest();
                interest.setInterestId(this.id);
                interest.setName(this.name);
                obj = interest;
            }
            
        }
        return obj;
    }
}
