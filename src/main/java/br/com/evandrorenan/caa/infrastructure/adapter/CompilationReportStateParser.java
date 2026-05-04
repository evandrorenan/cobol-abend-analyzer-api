package br.com.evandrorenan.caa.infrastructure.adapter;

import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.CompilationReport;

import java.util.Optional;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public interface CompilationReportStateParser<T> {
        /*
         * Interface genérica para parsing de chunks de texto do relatório de compilação.
         */
        T parse(String chunk, CompilationReport report);

        default MatchResult extractGroupsFromRegex(String line, Pattern pattern) {
                Matcher matcher = pattern.matcher(line);
                Stream<MatchResult> results = matcher.results();
                Optional<MatchResult> first = results.findFirst();
                return first.get();
        }
}
