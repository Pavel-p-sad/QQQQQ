package com.example.learning.service;
import com.example.learning.dto.GroupDto;
import com.example.learning.entity.Group;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.GroupMapper;
import com.example.learning.repository.GroupRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    @Transactional(readOnly = true)
    public GroupDto findById(Long id) {
        return groupMapper.toDto(groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group not found")));
    }

    public Page<GroupDto> findAll(Pageable pageable) {
        return groupRepository.findAll(pageable).map(groupMapper::toDto);
    }

    @Transactional
    public GroupDto create(GroupDto groupDto) {
        Group group = new Group();
        group.setGroupName(groupDto.groupName());
        Group saved = groupRepository.save(group);
        return groupMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        Group g = groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        groupRepository.delete(g);
    }

    @Transactional
    public GroupDto update(Long id, GroupDto groupDto) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        group.setGroupName(groupDto.groupName());
        return groupMapper.toDto(group);
    }
}