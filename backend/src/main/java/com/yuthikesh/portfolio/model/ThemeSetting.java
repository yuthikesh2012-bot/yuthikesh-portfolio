package com.yuthikesh.portfolio.model;

import jakarta.persistence.*;

@Entity
@Table(name = "theme_settings")
public class ThemeSetting {
    @Id
    private String profileKey = "default";

    private String preset = "crimson-dark";
    private String accentColor = "#dc141e";
    private boolean grainEnabled = true;

    public String getProfileKey() { return profileKey; }
    public void setProfileKey(String profileKey) { this.profileKey = profileKey; }
    public String getPreset() { return preset; }
    public void setPreset(String preset) { this.preset = preset; }
    public String getAccentColor() { return accentColor; }
    public void setAccentColor(String accentColor) { this.accentColor = accentColor; }
    public boolean isGrainEnabled() { return grainEnabled; }
    public void setGrainEnabled(boolean grainEnabled) { this.grainEnabled = grainEnabled; }
}
