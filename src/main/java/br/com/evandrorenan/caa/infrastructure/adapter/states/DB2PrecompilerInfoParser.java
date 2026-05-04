package br.com.evandrorenan.caa.infrastructure.adapter.states;

import br.com.evandrorenan.caa.infrastructure.adapter.CompilationReportStateParser;
import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.CompilationReport;
import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.DB2PrecompilerInfo;
import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.DB2PrecompilerMetadata;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.function.Predicate.not;

@Component
public class DB2PrecompilerInfoParser implements CompilationReportStateParser<DB2PrecompilerInfo> {

    private static final String DB2_VERSION = "db2Version";
    private static final String DB2_RELEASE = "db2Release";
    private static final String DBRM = "DBRM";
    private static final String OPTION = "OPTION";

    private static final Pattern DB2_VERSION_PATTERN = Pattern.compile("DB2 SQL PRECOMPILER.+?(?<" + DB2_VERSION + ">VERSION.+?)\\s" +
            "(?<" + DB2_RELEASE + ">REL.+?)\\s\\s.*");
    private static final Pattern DB2_BIND_MANAGER_NAME_PATTERN = Pattern.compile(".*?DBRM=(?<" + DBRM + ">.{8}).*");
    @SuppressWarnings("RegExpRedundantEscape") // O padrão de opções pode conter parênteses, vírgulas, pontos e hífens, além de letras e números.
    private static final Pattern DB2_OPTIONS_USED_PATTERN = Pattern.compile("^\\s*(?<" + OPTION + ">[A-Za-z0-9\\(\\),\\.-]+)\\s*$");

    public DB2PrecompilerInfo parse(String line, CompilationReport report) {
        tryMatchVersionAndRelease(line, report);
        tryMatchBindManagerName(line, report);
        tryMatchOptionsUsed(line, report);

        return report.getDb2PrecompilerInfo();
    }

    private void tryMatchVersionAndRelease(String line, CompilationReport report) {
        Matcher matcher = DB2_VERSION_PATTERN.matcher(line);
        if (matcher.find()) {
            var metadata = getOrCreateMetadata(report);

            Optional.ofNullable(matcher.group(DB2_VERSION))
                    .filter(not(String::isBlank))
                    .ifPresent(metadata::setDb2Version);
            Optional.ofNullable(matcher.group(DB2_RELEASE))
                    .filter(not(String::isBlank))
                    .ifPresent(metadata::setDb2Release);
        }
    }

    private void tryMatchBindManagerName(String line, CompilationReport report) {
        Matcher matcher = DB2_BIND_MANAGER_NAME_PATTERN.matcher(line);
        if (matcher.find()) {
            Optional.ofNullable(matcher.group(DBRM))
                    .filter(not(String::isBlank))
                    .ifPresent(db2BindManagerName -> getOrCreateMetadata(report).setBindManagerName(db2BindManagerName));
        }
    }

    private void tryMatchOptionsUsed(String line, CompilationReport report) {
        Matcher matcher = DB2_OPTIONS_USED_PATTERN.matcher(line);
        if (matcher.find()) {
            Optional.ofNullable(matcher.group(OPTION))
                    .filter(not(String::isBlank))
                    .ifPresent(optionUsed -> getOrCreateMetadata(report).getOrCreateOptionsUsed().add(optionUsed));
        }
    }

    private static DB2PrecompilerMetadata getOrCreateMetadata(CompilationReport report) {
        return report.getOrCreateDb2PrecompilerInfo().getOrCreateMetadata();
    }
}
