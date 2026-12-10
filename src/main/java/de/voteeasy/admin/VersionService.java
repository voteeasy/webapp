package de.voteeasy.admin;

import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.stereotype.Service;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

@Service
@Slf4j
public class VersionService {
    private static final DateTimeFormatter DISPLAY_TIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss '(UTC)'").withZone(ZoneOffset.UTC);
    private final BuildProperties buildProperties;
    private final GitProperties gitProperties;

    // TODO why is bean buildProperties not properly wired in?
    public VersionService(@Autowired(required = false) final BuildProperties buildProperties, @Autowired(required = false) final GitProperties gitProperties) {
        this.buildProperties = buildProperties;
        this.gitProperties = gitProperties;
    }

    public Map<String, String> getBuildProperties() {
        Map<String, String> resultingProperties = new TreeMap<>(Comparator.comparing(String::toString));

        if (buildProperties != null && buildProperties.getTime() != null && Strings.isNotEmpty(buildProperties.getVersion()) && Strings.isNotEmpty(buildProperties.getName())) {
            resultingProperties.put("buildTime", DISPLAY_TIME.format(buildProperties.getTime()));
            resultingProperties.put("version", buildProperties.getVersion());
            resultingProperties.put("name", buildProperties.getName());
        }

        return resultingProperties;
    }

    public Map<String, String> getGitProperties() {
        Map<String, String> resultingProperties = new TreeMap<>(Comparator.comparing(String::toString));

        if (gitProperties != null) {
            resultingProperties.put("commitId", gitProperties.getShortCommitId() == null? "\uD83E\uDEB9" : gitProperties.getShortCommitId());
            if (gitProperties.getCommitTime() != null) {
                resultingProperties.put("lastCommitTime", DISPLAY_TIME.format(gitProperties.getCommitTime()));
            }
            resultingProperties.put("branch", gitProperties.getBranch() == null? "\uD83E\uDEB9" : gitProperties.getBranch());
        }

        return resultingProperties;
    }

}
