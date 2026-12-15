package com.hangulflow.hangulflow.model;


import jakarta.persistence.*;

@Entity
@Table(name="avatar_configs")
public class AvatarConfig {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false, unique=true )
    private User user;

    @Column(nullable = false)
    private String avatarName="Minji";

    private String hairStyle = "long_wavy";
    private String hairColor = "#1a1a1a";
    private String outfit = "casual_hoodie";
    private String background = "seoul_cafe";
    private String voiceId = "ko-KR-female-1";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SpeechStyle speechStyle= SpeechStyle.JONDAETMAL;


    @Column(length = 200)
    private String personality = "Prietenoasă, răbdătoare și încurajatoare";

    public AvatarConfig(User user) {
        this.user = user;
    }

    public AvatarConfig() {

    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SpeechStyle getSpeechStyle() {
        return speechStyle;
    }

    public void setSpeechStyle(SpeechStyle speechStyle) {
        this.speechStyle = speechStyle;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    public String getVoiceId() {
        return voiceId;
    }

    public void setVoiceId(String voiceId) {
        this.voiceId = voiceId;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }

    public String getOutfit() {
        return outfit;
    }

    public void setOutfit(String outfit) {
        this.outfit = outfit;
    }

    public String getHairStyle() {
        return hairStyle;
    }

    public void setHairStyle(String hairStyle) {
        this.hairStyle = hairStyle;
    }

    public String getAvatarName() {
        return avatarName;
    }

    public void setAvatarName(String avatarName) {
        this.avatarName = avatarName;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
