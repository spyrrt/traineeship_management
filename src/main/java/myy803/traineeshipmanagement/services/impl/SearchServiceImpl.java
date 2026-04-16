package myy803.traineeshipmanagement.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.searchstrategies.SearchFactory;
import myy803.traineeshipmanagement.domainmodel.searchstrategies.SearchStrategy;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.services.SearchService;

@Service
public class SearchServiceImpl implements SearchService{

    @Autowired
    private SearchFactory searchFactory;

    @Override
    public List<PositionDto> searchPositions(SearchDto searchDto) {
        SearchStrategy searchStrategy = searchFactory.create(searchDto.getSelectedStrategy());
        return searchStrategy.searchPositions(searchDto);
    }

    @Override
    public List<ProfessorDto> searchProfessors(SearchDto searchDto) {
        SearchStrategy searchStrategy = searchFactory.create(searchDto.getSelectedStrategy());
        return searchStrategy.searchProfessors(searchDto);
    }
}
