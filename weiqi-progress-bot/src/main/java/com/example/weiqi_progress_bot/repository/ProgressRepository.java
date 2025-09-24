package com.example.weiqi_progress_bot.repository;

import com.example.weiqi_progress_bot.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ProgressRepository extends JpaRepository<Progress, Long> {

    /**
     * 指定した日付のデータを取得
     * @param date 検索する日付
     * @return 該当する進捗データ（存在しない場合はempty）
     */

    Optional<Progress> findByDate(LocalDate date);

    /**
     * 最新のデータを1件取得（昨日のデータ取得用）
     * @return 最新の進捗データ（データがない場合はnull）
     */

    Progress findTopByOrderByDateDesc();
}