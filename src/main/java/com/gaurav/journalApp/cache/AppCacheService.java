package com.gaurav.journalApp.cache;

import com.gaurav.journalApp.entity.ConfigJournalAppEntry;
import com.gaurav.journalApp.repository.ConfigJournalAppRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class AppCacheService {

    public enum keys{
        WEATHER_API;
    }

    @Autowired
    private ConfigJournalAppRepository configJournalAppRepository;

    public Map<String, String> APP_CACHE;

    @PostConstruct
    public void init(){
        APP_CACHE = new HashMap<>();
        List<ConfigJournalAppEntry> all = configJournalAppRepository.findAll();
        APP_CACHE = all.stream().collect(Collectors.toMap(ConfigJournalAppEntry::getKey, ConfigJournalAppEntry::getValue));
    }
}
