package lk.ijse.gdse72.back_end.service;

import lk.ijse.gdse72.back_end.dto.ReportDto;
import lk.ijse.gdse72.back_end.entity.Report;
import lk.ijse.gdse72.back_end.repository.ReportRepository;
import lk.ijse.gdse72.back_end.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReportService {
    @Autowired
    private ReportRepository reportRepository;
    @Autowired
    private UserRepository userRepository;
    public String save(ReportDto reportDto){
        reportRepository.save(
            new Report(userRepository.findByEmailsid(reportDto.getUser()),
            reportDto.getDate(),
            reportDto.getType(),
            reportDto.getAddress(),
            reportDto.getLevel(),
            reportDto.getDescription(),
            reportDto.getStates()
        ));
        return "Successfully saved";
    }

    public List<ReportDto> retrieve() {
        List<Report> list = reportRepository.findAll();
        List<ReportDto> newList = new ArrayList<>();
        for (Report report: list){
            newList.add(
                    new ReportDto(
                            report.getId(),
                            report.getUser().getAddress(),
                            report.getDate(),
                            report.getType(),
                            report.getAddress(),
                            report.getLevel(),
                            report.getDescription(),
                            report.getStates()
                    )
            );
        }
        return newList;
    }

    public String delete(String id) {
        Report report = reportRepository.getReferenceById(Long.parseLong(id));
        reportRepository.delete(report);
        return "Successfully Deleted";
    }

    public String update(String id, String level) {
        Report report = reportRepository.getReferenceById(Long.parseLong(id));
        report.setLevel(level);
        reportRepository.save(report);
        return "Successfully Deleted";
    }
}
